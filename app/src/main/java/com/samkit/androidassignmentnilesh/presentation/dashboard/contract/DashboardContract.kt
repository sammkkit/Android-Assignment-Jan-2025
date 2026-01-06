package com.samkit.androidassignmentnilesh.presentation.dashboard.contract

import com.samkit.androidassignmentnilesh.data.model.WidgetMeta


sealed class DashboardState {
    object Loading : DashboardState()
    data class Success(val widgets: List<WidgetMeta>) : DashboardState()
    data class Error(val message: String) : DashboardState()
}
sealed class DashboardEvent {
    object LoadDashboard : DashboardEvent()
}