package com.xsoin.babygrowth.feature.child

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.xsoin.babygrowth.core.data.repo.ChildrenRepository
import com.xsoin.babygrowth.core.model.Child
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class ChildListUiState(
    val children: List<Child> = emptyList()
)

@HiltViewModel
class ChildListViewModel @Inject constructor(
    private val repository: ChildrenRepository
) : ViewModel() {

    val uiState: StateFlow<ChildListUiState> = repository
        .observeChildren()
        .map { ChildListUiState(children = it) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ChildListUiState()
        )

    fun deleteChild(id: String) {
        viewModelScope.launch {
            repository.delete(id)
        }
    }
}
