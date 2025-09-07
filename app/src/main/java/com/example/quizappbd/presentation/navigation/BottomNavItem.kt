package com.example.quizappbd.presentation.navigation

import com.example.quizappbd.R

sealed class BottomNavItem(val route: String, val title: String, val icon: Int) {
    object Home: BottomNavItem(Screen.Home.route, "Home", R.drawable.ic_home)
    object Profile : BottomNavItem(Screen.Profile.route, "Profile", R.drawable.ic_profile)
    object Settings : BottomNavItem(Screen.Settings.route, "Settings", R.drawable.ic_settings)


    companion object {
        fun getItems(): List<BottomNavItem> {
            return listOf(Home, Profile, Settings)
        }

        fun findByRoute(route: String): BottomNavItem {
            return getItems().find { it.route == route } ?: Home
        }
    }
}