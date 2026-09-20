package com.yan.rubotimer.ui.screen.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

import com.yan.rubotimer.ui.screen.timer.TimerScreen

sealed class Screen(val route: String, val title: String) {
    object Timer : Screen("timer", "Rubo Timer")
    object Stats : Screen("stats", "Stats Summary")
    object Settings : Screen("settings", "Settings")
}

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Timer.route
    ) {
        composable(Screen.Timer.route) { TimerScreen() }
        composable(Screen.Stats.route) {  }
        composable(Screen.Settings.route) {  }
    }
}
