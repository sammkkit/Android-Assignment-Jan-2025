package com.samkit.androidassignmentnilesh.data.remote

import com.samkit.androidassignmentnilesh.data.model.BannerConfig
import com.samkit.androidassignmentnilesh.data.model.ListWidgetConfig
import com.samkit.androidassignmentnilesh.data.model.WidgetMeta

object DataGenerators {

    fun getDashboardMetadata(): List<WidgetMeta> {
        return listOf(
            WidgetMeta(type = "banner", instanceId = "upcoming"),
            WidgetMeta(type = "list", instanceId = "movies"),
            WidgetMeta(type = "banner", instanceId = "featured"),
            WidgetMeta(type = "list", instanceId = "error_demo"),
            WidgetMeta(type = "list", instanceId = "music"),
            WidgetMeta(type = "banner", instanceId = "discounts"),
            WidgetMeta(type = "list", instanceId = "sports"),
            WidgetMeta(type = "list", instanceId = "books")
        )
    }

    fun getBannerData(instanceId: String): List<BannerConfig> {
        return when (instanceId) {

            "upcoming" -> listOf(
                BannerConfig("Mega Sale", "Up to 60% off"),
                BannerConfig("New Arrivals", "Fresh styles just dropped"),
                BannerConfig("Limited Offer", "Ends tonight")
            )

            "featured" -> listOf(
                BannerConfig("Featured Laptop", "Top pick of 2025"),
                BannerConfig("Editor's Choice", "Highly rated products")
            )

            "discounts" -> listOf(
                BannerConfig("Festive Deals", "Extra 10% cashback"),
                BannerConfig("Clearance Sale", "Last chance items"),
                BannerConfig("Student Offers", "Special pricing for students")
            )

            else -> listOf(
                BannerConfig("Welcome Back", "Glad to see you again"),
                BannerConfig("What's New", "Check latest updates")
            )
        }
    }

    fun getListData(instanceId: String): List<ListWidgetConfig> {
        return when (instanceId) {

            "movies" -> listOf(
                ListWidgetConfig("3 Idiots", "Rajkumar Hirani"),
                ListWidgetConfig("Inception", "Christopher Nolan"),
                ListWidgetConfig("Interstellar", "Christopher Nolan"),
                ListWidgetConfig("Chennai Express", "Rohit Shetty")
            )

            "music" -> listOf(
                ListWidgetConfig("Shape of You", "Ed Sheeran"),
                ListWidgetConfig("Blinding Lights", "The Weeknd"),
                ListWidgetConfig("Night Changes", "One Direction"),
                ListWidgetConfig("End of Beginning", "DJO")
            )

            "sports" -> listOf(
                ListWidgetConfig("Cricket", "World Cup Highlights"),
                ListWidgetConfig("Football", "Champions League"),
                ListWidgetConfig("Tennis", "Grand Slam Updates"),
                ListWidgetConfig("Formula 1", "Race Weekend")
            )

            "books" -> listOf(
                ListWidgetConfig("Atomic Habits", "James Clear"),
                ListWidgetConfig("Deep Work", "Cal Newport"),
                ListWidgetConfig("Clean Code", "Robert C. Martin"),
                ListWidgetConfig("The Alchemist", "Paulo Coelho")
            )

            "error_demo" -> emptyList() // actual error simulated in ApiService

            else -> listOf(
                ListWidgetConfig("User 1", "Unknown"),
                ListWidgetConfig("User 2", "Unknown"),
                ListWidgetConfig("User 3", "Unknown")
            )
        }
    }
}
