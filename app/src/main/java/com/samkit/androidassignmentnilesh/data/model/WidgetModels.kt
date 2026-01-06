package com.samkit.androidassignmentnilesh.data.model

import kotlinx.serialization.Serializable

/**
 * Represents the raw metadata.
 */
@Serializable
data class WidgetMeta(
    val type: String,
    val instanceId: String
){
    val widgetType: WidgetType
        get() = WidgetType.fromValue(type)
}

/**
 * Configuration for a single banner item.
 */
data class BannerConfig(
    val title: String,
    val subtitle: String
)

/**
 * Configuration for a single list item.
 */
data class ListWidgetConfig(
    val name: String,
    val surname: String
)