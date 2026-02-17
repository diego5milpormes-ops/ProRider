package com.prorider.ui.navigation

import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.prorider.ui.screens.DashboardScreen
import com.prorider.ui.screens.GarageScreen
import com.prorider.ui.screens.MaintenanceScreen

@Composable
fun ProRiderApp(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val tabs = listOf(
        AppRoute.Dashboard,
        AppRoute.Garage,
        AppRoute.Maintenance
    )

    Scaffold(
        modifier = modifier,
        bottomBar = {
            NavigationBar {
                val currentEntry by navController.currentBackStackEntryAsState()
                val currentDestination = currentEntry?.destination

                tabs.forEach { route ->
                    NavigationBarItem(
                        selected = currentDestination?.hierarchy?.any { it.route == route.route } == true,
                        onClick = {
                            navController.navigate(route.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        label = { Text(route.label) },
                        icon = {}
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = AppRoute.Dashboard.route,
            modifier = Modifier
        ) {
            composable(AppRoute.Dashboard.route) {
                DashboardScreen(innerPadding)
            }
            composable(AppRoute.Garage.route) {
                GarageScreen(innerPadding)
            }
            composable(AppRoute.Maintenance.route) {
                MaintenanceScreen(innerPadding)
            }
        }
    }
}

sealed class AppRoute(val route: String, val label: String) {
    data object Dashboard : AppRoute("dashboard", "Início")
    data object Garage : AppRoute("garage", "Garagem")
    data object Maintenance : AppRoute("maintenance", "Semáforo")
}
