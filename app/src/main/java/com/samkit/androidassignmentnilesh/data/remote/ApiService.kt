package com.samkit.androidassignmentnilesh.data.remote

import com.samkit.androidassignmentnilesh.data.model.BannerConfig
import com.samkit.androidassignmentnilesh.data.model.ListWidgetConfig
import com.samkit.androidassignmentnilesh.data.model.WidgetMeta
import kotlinx.coroutines.delay
import kotlin.random.Random

class ApiService {

    suspend fun fetchDashboardStructure(): List<WidgetMeta> {
        delay(1000)
        return DataGenerators.getDashboardMetadata()
    }

    suspend fun fetchBannerData(instanceId: String): List<BannerConfig> {
        delay(500)
        return DataGenerators.getBannerData(instanceId)
    }

    suspend fun fetchListData(instanceId: String): List<ListWidgetConfig> {

        when (instanceId) {
            "error_demo" -> {
                delay(2000)
                throw Exception("Simulated Network Error")
            }

            "music" -> {
                delay(4000)
            }

            else -> {
                delay(2000)
            }
        }

        return DataGenerators.getListData(instanceId)
    }

}