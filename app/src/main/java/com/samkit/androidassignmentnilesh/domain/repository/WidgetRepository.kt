package com.samkit.androidassignmentnilesh.domain.repository


import com.samkit.androidassignmentnilesh.data.model.BannerConfig
import com.samkit.androidassignmentnilesh.data.model.ListWidgetConfig
import com.samkit.androidassignmentnilesh.data.model.WidgetMeta
import com.samkit.androidassignmentnilesh.domain.util.Resource
import kotlinx.coroutines.flow.Flow

interface WidgetRepository {

    fun getDashboardStructure(): Flow<Resource<List<WidgetMeta>>>

    fun getBannerData(instanceId: String): Flow<Resource<List<BannerConfig>>>

    fun getListData(instanceId: String): Flow<Resource<List<ListWidgetConfig>>>
}
