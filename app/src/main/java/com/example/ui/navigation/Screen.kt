package com.example.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.DateRange
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.MoreHoriz
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Home : Screen("home", "Home", Icons.Rounded.Home)
    object Explore : Screen("explore", "Explore", Icons.Rounded.Explore)
    object Plan : Screen("plan", "Plan", Icons.Rounded.DateRange)
    object Festivals : Screen("festivals", "Festivals", Icons.Rounded.DateRange)
    object More : Screen("more", "More", Icons.Rounded.MoreHoriz)
    
    // Screens without bottom nav
    object TempleDetail : Screen("temple_detail/{templeId}", "Temple", Icons.Rounded.Home) {
        fun createRoute(templeId: String) = "temple_detail/$templeId"
    }
}

val BottomNavScreens = listOf(
    Screen.Home,
    Screen.Explore,
    Screen.Plan,
    Screen.Festivals,
    Screen.More
)
