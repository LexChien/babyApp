package com.xsoin.babygrowth.feature.measurement

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.xsoin.babygrowth.core.data.repo.ChildrenRepository
import com.xsoin.babygrowth.core.data.repo.MeasurementsRepository
import com.xsoin.babygrowth.core.model.Measurement
import dagger.hilt.android.lifecycle.HiltViewModel
import java.util.UUID
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.datetime.Clock
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime

@HiltViewModel
class MeasurementHistoryViewModel @Inject constructor(
    private val measurementsRepository: MeasurementsRepository,
    private val childrenRepository: ChildrenRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val childId: String = savedStateHandle.get<String>("childId")
        ?: throw IllegalArgumentException("childId is required")

    private val _uiState = MutableStateFlow(MeasurementHistoryUiState(isLoading = true))
    val uiState: StateFlow<MeasurementHistoryUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val child = childrenRepository.getChild(childId)
            if (child == null) {
                _uiState.update { it.copy(isLoading = false, errorMessage = "找不到孩子資料") }
                return@launch
            }
            _uiState.update {
                it.copy(
                    childName = child.name,
                    childBirthDate = child.birthDate,
                    minDate = child.birthDate,
                    maxDate = Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault()).date,
                    isLoading = false
                )
            }
        }

        measurementsRepository.observeMeasurements(childId)
            .onEach { list ->
                _uiState.update { state ->
                    state.copy(
                        measurements = list
                            .sortedByDescending { it.date }
                            .map { it.toItem() }
                    )
                }
            }
            .launchIn(viewModelScope)
    }

    fun saveMeasurement(
        measurementId: String?,
        date: LocalDate,
        height: Double?,
        weight: Double?,
        headCircumference: Double?
    ) {
        viewModelScope.launch {
            val targetId = measurementId ?: UUID.randomUUID().toString()
            val measurement = Measurement(
                id = targetId,
                childId = childId,
                date = date,
                heightCm = height,
                weightKg = weight,
                headCircumferenceCm = headCircumference,
                note = null
            )
            measurementsRepository.upsert(measurement)
        }
    }

    fun deleteMeasurement(measurementId: String) {
        viewModelScope.launch {
            measurementsRepository.delete(measurementId)
        }
    }
}

data class MeasurementHistoryUiState(
    val childName: String = "",
    val childBirthDate: LocalDate? = null,
    val minDate: LocalDate? = null,
    val maxDate: LocalDate? = null,
    val measurements: List<MeasurementItem> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

data class MeasurementItem(
    val id: String,
    val date: LocalDate,
    val heightCm: Double?,
    val weightKg: Double?,
    val headCircumferenceCm: Double?
)

private fun Measurement.toItem(): MeasurementItem = MeasurementItem(
    id = id,
    date = date,
    heightCm = heightCm,
    weightKg = weightKg,
    headCircumferenceCm = headCircumferenceCm
)
