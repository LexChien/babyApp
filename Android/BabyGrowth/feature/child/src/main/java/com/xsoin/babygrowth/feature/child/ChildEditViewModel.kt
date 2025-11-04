package com.xsoin.babygrowth.feature.child

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.xsoin.babygrowth.core.data.repo.ChildrenRepository
import com.xsoin.babygrowth.core.data.repo.MeasurementsRepository
import com.xsoin.babygrowth.core.model.Child
import com.xsoin.babygrowth.core.model.Measurement
import com.xsoin.babygrowth.core.model.Sex
import dagger.hilt.android.lifecycle.HiltViewModel
import java.util.UUID
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.datetime.Clock
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime

private val MIN_BIRTH_DATE: LocalDate = LocalDate(1900, 1, 1)
private val MAX_BIRTH_DATE: LocalDate = Clock.System.now()
    .toLocalDateTime(TimeZone.currentSystemDefault())
    .date

data class ChildEditUiState(
    val childId: String? = null,
    val name: String = "",
    val birthDate: LocalDate = MAX_BIRTH_DATE,
    val heightInput: String = "",
    val weightInput: String = "",
    val headCircumferenceInput: String = "",
    val minBirthDate: LocalDate = MIN_BIRTH_DATE,
    val maxBirthDate: LocalDate = MAX_BIRTH_DATE,
    val isSaving: Boolean = false,
    val errorMessage: String? = null
) {
    val isSaveEnabled: Boolean get() = name.isNotBlank() && !isSaving
    val isExisting: Boolean get() = childId != null
}

@HiltViewModel
class ChildEditViewModel @Inject constructor(
    private val childrenRepository: ChildrenRepository,
    private val measurementsRepository: MeasurementsRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _uiState = MutableStateFlow(ChildEditUiState())
    val uiState: StateFlow<ChildEditUiState> = _uiState.asStateFlow()

    private val childIdFromArgs: String? = savedStateHandle.get<String>("childId")?.takeIf { it.isNotBlank() }

    init {
        if (childIdFromArgs != null) {
            viewModelScope.launch {
                childrenRepository.getChild(childIdFromArgs)?.let { existing ->
                    _uiState.update {
                        it.copy(
                            childId = existing.id,
                            name = existing.name,
                            birthDate = existing.birthDate
                        )
                    }
                }
            }
        }
    }

    fun onNameChanged(value: String) {
        _uiState.update { state ->
            state.copy(name = value, errorMessage = null)
        }
    }

    fun onBirthDateChanged(date: LocalDate) {
        val clamped = date.coerceIn(MIN_BIRTH_DATE, MAX_BIRTH_DATE)
        _uiState.update { it.copy(birthDate = clamped) }
    }

    fun onHeightChanged(value: String) {
        _uiState.update { it.copy(heightInput = value, errorMessage = null) }
    }

    fun onWeightChanged(value: String) {
        _uiState.update { it.copy(weightInput = value, errorMessage = null) }
    }

    fun onHeadCircumferenceChanged(value: String) {
        _uiState.update { it.copy(headCircumferenceInput = value, errorMessage = null) }
    }

    fun save(onSaved: () -> Unit) {
        val trimmedName = _uiState.value.name.trim()
        val heightText = _uiState.value.heightInput.trim()
        val weightText = _uiState.value.weightInput.trim()
        val headText = _uiState.value.headCircumferenceInput.trim()

        if (trimmedName.isEmpty()) {
            _uiState.update { it.copy(errorMessage = "請輸入名字") }
            return
        }

        val heightValue = heightText.takeIf { it.isNotEmpty() }?.toDoubleOrNull()
        val weightValue = weightText.takeIf { it.isNotEmpty() }?.toDoubleOrNull()
        val headValue = headText.takeIf { it.isNotEmpty() }?.toDoubleOrNull()

        if ((heightText.isNotEmpty() && heightValue == null) ||
            (weightText.isNotEmpty() && weightValue == null) ||
            (headText.isNotEmpty() && headValue == null)) {
            _uiState.update { it.copy(errorMessage = "請輸入正確的數字格式") }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, errorMessage = null) }
            val targetId = _uiState.value.childId ?: UUID.randomUUID().toString()
            val child = Child(
                id = targetId,
                name = trimmedName,
                birthDate = _uiState.value.birthDate,
                sex = Sex.OTHER
            )
            childrenRepository.upsert(child)

            if (heightValue != null || weightValue != null || headValue != null) {
                val measurement = Measurement(
                    id = UUID.randomUUID().toString(),
                    childId = targetId,
                    date = Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault()).date,
                    heightCm = heightValue,
                    weightKg = weightValue,
                    headCircumferenceCm = headValue,
                    note = null
                )
                measurementsRepository.upsert(measurement)
            }

            _uiState.value = ChildEditUiState()
            onSaved()
        }
    }

    fun delete(onDeleted: () -> Unit) {
        val targetId = _uiState.value.childId ?: return
        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, errorMessage = null) }
            childrenRepository.delete(targetId)
            _uiState.value = ChildEditUiState()
            onDeleted()
        }
    }
}
