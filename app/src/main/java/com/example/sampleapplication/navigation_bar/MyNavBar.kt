package com.example.sampleapplication.navigation_bar

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import androidx.savedstate.savedState

@Composable
fun MyNavBar(navController: NavHostController, key: String) {
    var navItemList =
        listOf(
            NavItemData("Home", Icons.Default.Home, NavBarRoutes.Home),
            NavItemData("Search", Icons.Default.Search, NavBarRoutes.Search),
            NavItemData("Notification", Icons.Default.Notifications, NavBarRoutes.Notification),
            NavItemData("Profile", Icons.Default.Person, NavBarRoutes.Profile)
        )

    NavigationBar {

        navItemList.forEach { item ->
            NavigationBarItem(
                selected = item.title == key,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = ""
                    )
                },
                label = {
                    Text(text = item.title)
                },
                alwaysShowLabel = false,
                colors = NavigationBarItemDefaults.colors(
                    selectedTextColor = Color.Blue,
                    selectedIconColor = Color.Blue,
                    indicatorColor = Color.Blue.copy(alpha = 0.1f),
                    unselectedTextColor = Color.Gray,
                    unselectedIconColor = Color.Gray
                )
            )
        }
    }
}

data class NavItemData(
    val title: String,
    val icon: ImageVector,
    val route: NavBarRoutes
)