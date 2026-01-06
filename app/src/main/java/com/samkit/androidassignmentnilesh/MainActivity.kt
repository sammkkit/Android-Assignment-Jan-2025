package com.samkit.androidassignmentnilesh

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.samkit.androidassignmentnilesh.data.remote.ApiService
import com.samkit.androidassignmentnilesh.data.repository.WidgetRepositoryImpl
import com.samkit.androidassignmentnilesh.domain.repository.WidgetRepository
import com.samkit.androidassignmentnilesh.presentation.dashboard.screen.DashboardScreen
import com.samkit.androidassignmentnilesh.presentation.dashboard.viewmodels.DashboardViewModel
import com.samkit.androidassignmentnilesh.presentation.dashboard.viewmodels.ListWidgetViewModel
import com.samkit.androidassignmentnilesh.ui.theme.AndroidAssignmentNileshTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidAssignmentNileshTheme {
                val apiService: ApiService = ApiService()
                val repository : WidgetRepository = WidgetRepositoryImpl(apiService)
                val dashboardViewModel = DashboardViewModel(
                    repository = repository
                )
                val listWidgetViewModel : ListWidgetViewModel = ListWidgetViewModel(
                    repository = repository
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = 48.dp, bottom = 16.dp)
                    ,

                ) {
                    DashboardScreen(
                        dashboardViewModel = dashboardViewModel,
                        listViewModel = listWidgetViewModel
                    )
                }
            }
        }
    }
}