package com.samkit.androidassignmentnilesh.data.model

enum class WidgetType(val key: String) {
    BANNER("banner"),
    LIST("list"),
    UNKNOWN("unknown");

    companion object {
        fun fromValue(value: String): WidgetType {
            return entries.find { it.key == value } ?: UNKNOWN
        }
    }
}