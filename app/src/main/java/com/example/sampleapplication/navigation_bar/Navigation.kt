package com.example.sampleapplication.navigation_bar

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.sampleapplication.ToolBar

@Composable
fun Navigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = NavBarRoutes.Home) {

        composable<NavBarRoutes.Home> {
            NavBarHomeScreen(navController)
        }
        composable<NavBarRoutes.Search> {
            NavBarSearch(navController)
        }
        composable<NavBarRoutes.Notification> {
            NavBarNotification(navController)
        }
        composable<NavBarRoutes.Profile> {
            NavBarProfile(navController)
        }
    }
}