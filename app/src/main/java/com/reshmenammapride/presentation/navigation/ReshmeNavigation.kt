package com.reshmenammapride.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.reshmenammapride.presentation.screens.dashboard.DashboardScreen
import com.reshmenammapride.presentation.screens.splash.SplashScreen
import com.reshmenammapride.presentation.screens.onboarding.OnboardingScreen
import com.reshmenammapride.presentation.screens.auth.LoginScreen
import com.reshmenammapride.presentation.screens.batch.AddBatchScreen
import com.reshmenammapride.presentation.screens.batch.BatchDetailsScreen
import com.reshmenammapride.presentation.screens.climate.ClimateEntryScreen
import com.reshmenammapride.presentation.screens.history.HistoryScreen
import com.reshmenammapride.presentation.screens.analytics.AnalyticsScreen
import com.reshmenammapride.presentation.screens.ai.AIScreen
import com.reshmenammapride.presentation.screens.settings.SettingsScreen

@Composable
fun ReshmeNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(onSplashFinished = {
                navController.navigate(Screen.Onboarding.route) {
                    popUpTo(Screen.Splash.route) { inclusive = true }
                }
            })
        }
        composable(Screen.Onboarding.route) {
            OnboardingScreen(onFinished = {
                navController.navigate(Screen.Login.route) {
                    popUpTo(Screen.Onboarding.route) { inclusive = true }
                }
            })
        }
        composable(Screen.Login.route) {
            LoginScreen(onLoginSuccess = {
                navController.navigate(Screen.Dashboard.route) {
                    popUpTo(Screen.Login.route) { inclusive = true }
                }
            })
        }
        composable(Screen.Dashboard.route) {
            DashboardScreen(
                onAddBatch = { navController.navigate(Screen.AddBatch.route) },
                onBatchClick = { batchId -> navController.navigate(Screen.BatchDetails.createRoute(batchId)) },
                onAIAsk = { navController.navigate(Screen.AIScreen.route) },
                onSettings = { navController.navigate(Screen.Settings.route) }
            )
        }
        composable(Screen.AddBatch.route) {
            AddBatchScreen(onBatchAdded = { navController.popBackStack() })
        }
        composable(
            route = Screen.BatchDetails.route,
            arguments = listOf(navArgument("batchId") { type = NavType.LongType })
        ) {
            val batchId = it.arguments?.getLong("batchId") ?: -1L
            BatchDetailsScreen(
                batchId = batchId,
                onAddClimate = { navController.navigate(Screen.ClimateEntry.createRoute(batchId)) },
                onViewHistory = { navController.navigate(Screen.History.createRoute(batchId)) },
                onViewAnalytics = { navController.navigate(Screen.Analytics.createRoute(batchId)) },
                onBack = { navController.popBackStack() }
            )
        }
        composable(
            route = Screen.ClimateEntry.route,
            arguments = listOf(navArgument("batchId") { type = NavType.LongType })
        ) {
            val batchId = it.arguments?.getLong("batchId") ?: -1L
            ClimateEntryScreen(batchId = batchId, onEntrySaved = { navController.popBackStack() })
        }
        composable(
            route = Screen.History.route,
            arguments = listOf(navArgument("batchId") { type = NavType.LongType })
        ) {
            val batchId = it.arguments?.getLong("batchId") ?: -1L
            HistoryScreen(batchId = batchId, onBack = { navController.popBackStack() })
        }
        composable(
            route = Screen.Analytics.route,
            arguments = listOf(navArgument("batchId") { type = NavType.LongType })
        ) {
            val batchId = it.arguments?.getLong("batchId") ?: -1L
            AnalyticsScreen(batchId = batchId, onBack = { navController.popBackStack() })
        }
        composable(Screen.AIScreen.route) {
            AIScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Settings.route) {
            SettingsScreen(onBack = { navController.popBackStack() })
        }
    }
}
