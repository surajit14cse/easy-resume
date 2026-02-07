package com.example.resumecraft.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.resumecraft.navigation.Destinations.EDITOR_ROUTE
import com.example.resumecraft.navigation.Destinations.HOME_ROUTE
import com.example.resumecraft.navigation.Destinations.PREVIEW_ROUTE
import androidx.compose.material3.Text
import com.example.resumecraft.ui.screens.home.HomeScreen

@Composable
fun ResumeCraftNavHost(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = HOME_ROUTE,
        modifier = modifier
    ) {
        composable(HOME_ROUTE) {
            HomeScreen(
                onCreateResumeClick = {
                    navController.navigate(EDITOR_ROUTE)
                }
            )
        }
        composable(EDITOR_ROUTE) {
            // Placeholder for Editor Screen
            Text("Editor Screen - Coming Soon")
        }
        composable(PREVIEW_ROUTE) {
            // Placeholder for Preview Screen
            Text("Preview Screen - Coming Soon")
        }
    }
}