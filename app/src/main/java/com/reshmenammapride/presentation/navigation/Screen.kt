package com.reshmenammapride.presentation.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Onboarding : Screen("onboarding")
    object Login : Screen("login")
    object Dashboard : Screen("dashboard")
    object AddBatch : Screen("add_batch")
    object BatchDetails : Screen("batch_details/{batchId}") {
        fun createRoute(batchId: Long) = "batch_details/$batchId"
    }
    object ClimateEntry : Screen("climate_entry/{batchId}") {
        fun createRoute(batchId: Long) = "climate_entry/$batchId"
    }
    object History : Screen("history/{batchId}") {
        fun createRoute(batchId: Long) = "history/$batchId"
    }
    object Analytics : Screen("analytics/{batchId}") {
        fun createRoute(batchId: Long) = "analytics/$batchId"
    }
    object AIScreen : Screen("ai_screen")
    object Settings : Screen("settings")
}
