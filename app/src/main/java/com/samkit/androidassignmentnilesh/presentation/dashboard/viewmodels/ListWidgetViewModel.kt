package com.samkit.androidassignmentnilesh.presentation.dashboard.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.samkit.androidassignmentnilesh.data.model.ListWidgetConfig
import com.samkit.androidassignmentnilesh.domain.repository.WidgetRepository // Assuming you have this
import com.samkit.androidassignmentnilesh.domain.util.Resource
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.concurrent.ConcurrentHashMap

// state for a single list widget
sealed class ListWidgetState {
    object Loading : ListWidgetState()
    data class Success(val items: List<ListWidgetConfig>) : ListWidgetState()
    data class Error(val message: String) : ListWidgetState()
}

class ListWidgetViewModel(
    private val repository: WidgetRepository
) : ViewModel() {

    private val _widgetStates = ConcurrentHashMap<String, MutableStateFlow<ListWidgetState>>()

    fun getWidgetState(instanceId: String): StateFlow<ListWidgetState> {
        return _widgetStates.getOrPut(instanceId) {
            MutableStateFlow<ListWidgetState>(ListWidgetState.Loading).also {
                fetchWidgetData(instanceId, it)
            }
        }.asStateFlow()
    }
    fun clearWidgetState(instanceId: String) {
        _widgetStates.remove(instanceId)
    }
    private fun fetchWidgetData(instanceId: String, stateFlow: MutableStateFlow<ListWidgetState>) {
        viewModelScope.launch {
            repository.getListData(instanceId)
                .collect { result ->
                    when (result) {
                        is Resource.Loading -> {
                            stateFlow.value = ListWidgetState.Loading
                        }
                        is Resource.Success -> {
                            stateFlow.value = ListWidgetState.Success(result.data ?: emptyList())
                        }
                        is Resource.Error -> {
                            stateFlow.value = ListWidgetState.Error(result.message ?: "Unknown Error")
                        }
                    }
                }
        }
    }
}