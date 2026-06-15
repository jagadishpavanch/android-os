package com.example.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.ui.components.BottomNavBar
import com.example.ui.screens.explore.ExploreScreen
import com.example.ui.screens.festivals.FestivalsScreen
import com.example.ui.screens.home.HomeScreen
import com.example.ui.screens.more.MoreScreen
import com.example.ui.screens.plan.PlanScreen
import com.example.ui.screens.detail.TempleDetailScreen

@Composable
fun AppNavigation(navController: NavHostController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val showBottomNav = currentRoute in BottomNavScreens.map { it.route }

    Scaffold(
        bottomBar = {
            if (showBottomNav) {
                BottomNavBar(navController = navController, currentRoute = currentRoute)
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Home.route) {
                HomeScreen(onNavigateToTemple = { id -> 
                    navController.navigate(Screen.TempleDetail.createRoute(id))
                })
            }
            composable(Screen.Explore.route) {
                ExploreScreen(onNavigateToTemple = { id ->
                    navController.navigate(Screen.TempleDetail.createRoute(id))
                })
            }
            composable(Screen.Plan.route) {
                PlanScreen()
            }
            composable(Screen.Festivals.route) {
                FestivalsScreen()
            }
            composable(Screen.More.route) {
                MoreScreen()
            }
            composable(Screen.TempleDetail.route) { backStackEntry ->
                val templeId = backStackEntry.arguments?.getString("templeId") ?: ""
                TempleDetailScreen(templeId = templeId, onBack = { navController.popBackStack() })
            }
        }
    }
}
