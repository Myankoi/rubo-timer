package com.yan.rubotimer.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.yan.rubotimer.ui.components.AppBottomBar
import com.yan.rubotimer.ui.components.AppTopBar
import com.yan.rubotimer.ui.screen.navigation.AppNavGraph
import com.yan.rubotimer.ui.screen.navigation.Screen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            val currentRoute = navController.currentBackStackEntryFlow.collectAsState(null).value?.destination?.route

            Scaffold(
                topBar = { AppTopBar(title = when (currentRoute) {
                    Screen.Timer.route -> "Rubo Timer"
                    Screen.Stats.route -> "Stats Summary"
                    Screen.Settings.route -> "Settings"
                    else -> ""
                }) },
                bottomBar = { AppBottomBar(navController) }
            ) { innerPadding ->
                Surface(modifier = Modifier.padding(innerPadding)) {
                    AppNavGraph(navController)
                }
            }
        }
    }
}
