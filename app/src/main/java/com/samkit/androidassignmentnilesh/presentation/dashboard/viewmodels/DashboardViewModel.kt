package com.samkit.androidassignmentnilesh.presentation.dashboard.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.samkit.androidassignmentnilesh.domain.repository.WidgetRepository
import com.samkit.androidassignmentnilesh.domain.util.Resource
import com.samkit.androidassignmentnilesh.presentation.dashboard.contract.DashboardEvent
import com.samkit.androidassignmentnilesh.presentation.dashboard.contract.DashboardState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DashboardViewModel(
    private val repository: WidgetRepository
) : ViewModel() {

    private val _state = MutableStateFlow<DashboardState>(DashboardState.Loading)
    val state: StateFlow<DashboardState> = _state.asStateFlow()

    init {
        onEvent(DashboardEvent.LoadDashboard)
    }

    fun onEvent(event: DashboardEvent) {
        when (event) {
            is DashboardEvent.LoadDashboard -> fetchDashboard()
        }
    }

    private fun fetchDashboard() {
        viewModelScope.launch {
            repository.getDashboardStructure().collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _state.value = DashboardState.Loading
                    }
                    is Resource.Success -> {
                        _state.value = DashboardState.Success(result.data ?: emptyList())
                    }
                    is Resource.Error -> {
                        _state.value = DashboardState.Error(result.message ?: "Unknown Error")
                    }
                }
            }
        }
    }
}