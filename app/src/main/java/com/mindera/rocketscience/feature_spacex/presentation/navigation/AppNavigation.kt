package com.mindera.rocketscience.feature_spacex.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mindera.rocketscience.feature_spacex.presentation.launcheslists.LaunchesListScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(
        navController = navController, startDestination = Screens.HomeScreen.route
    ) {
        composable(Screens.HomeScreen.route) {
            LaunchesListScreen()
        }
    }
}