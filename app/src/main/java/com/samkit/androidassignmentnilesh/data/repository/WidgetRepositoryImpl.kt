package com.samkit.androidassignmentnilesh.data.repository

import com.samkit.androidassignmentnilesh.data.model.BannerConfig
import com.samkit.androidassignmentnilesh.data.model.ListWidgetConfig
import com.samkit.androidassignmentnilesh.data.model.WidgetMeta
import com.samkit.androidassignmentnilesh.data.remote.ApiService
import com.samkit.androidassignmentnilesh.domain.repository.WidgetRepository
import com.samkit.androidassignmentnilesh.domain.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow

class WidgetRepositoryImpl(
    private val api: ApiService
) : WidgetRepository {

    override fun getDashboardStructure(): Flow<Resource<List<WidgetMeta>>> =
        flow {
            emit(Resource.Loading())
            val result = api.fetchDashboardStructure()
            emit(Resource.Success(result))
        }.catch { e ->
            emit(Resource.Error("Failed to load dashboard: ${e.message}"))
        }

    override fun getBannerData(instanceId: String): Flow<Resource<List<BannerConfig>>> =
        flow {
            emit(Resource.Loading())
            val result = api.fetchBannerData(instanceId)
            emit(Resource.Success(result))
        }.catch { e ->
            emit(Resource.Error("Failed to load banner: ${e.message}"))
        }

    override fun getListData(instanceId: String): Flow<Resource<List<ListWidgetConfig>>> =
        flow {
            emit(Resource.Loading())
            val result = api.fetchListData(instanceId)
            emit(Resource.Success(result))
        }.catch { e ->
            emit(Resource.Error(e.message ?: "Unknown error"))
        }
}
