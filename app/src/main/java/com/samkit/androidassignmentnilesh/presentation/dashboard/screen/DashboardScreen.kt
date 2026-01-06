package com.samkit.androidassignmentnilesh.presentation.dashboard.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.samkit.androidassignmentnilesh.data.model.WidgetType
import com.samkit.androidassignmentnilesh.presentation.dashboard.components.BannerWidget
import com.samkit.androidassignmentnilesh.presentation.dashboard.components.ListWidget
import com.samkit.androidassignmentnilesh.presentation.dashboard.contract.DashboardState
import com.samkit.androidassignmentnilesh.presentation.dashboard.viewmodels.DashboardViewModel
import com.samkit.androidassignmentnilesh.presentation.dashboard.viewmodels.ListWidgetViewModel

@Composable
fun DashboardScreen(
    dashboardViewModel: DashboardViewModel,
    listViewModel: ListWidgetViewModel
) {
    val state = dashboardViewModel.state.collectAsState().value

    Box(modifier = Modifier.fillMaxSize()) {
        when (state) {
            is DashboardState.Loading -> {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }

            is DashboardState.Error -> {
                Text(
                    text = state.message,
                    color = Color.Red,
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            is DashboardState.Success -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(vertical = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(
                        items = state.widgets,
                        key = { it.instanceId }
                    ) { widget ->
                        when (widget.widgetType) {
                            WidgetType.BANNER -> {
                                BannerWidget(instanceId = widget.instanceId)
                            }

                            WidgetType.LIST -> {
                                ListWidget(
                                    instanceId = widget.instanceId,
                                    viewModel = listViewModel
                                )
                            }

                            WidgetType.UNKNOWN -> {
                                Text(
                                    text = "Unknown Widget Type",
                                    color = Color.Gray,
                                    modifier = Modifier.padding(16.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
