package com.example.quizappbd.presentation.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.quizappbd.presentation.components.bottombar.BottomNavigationBar
import com.example.quizappbd.presentation.navigation.Screen
import com.example.quizappbd.presentation.viewmodel.QuizViewModel

@Composable
fun MainScreen(parentNavController: NavHostController, viewModel: QuizViewModel) {
    val nestedNavController = rememberNavController()

    Scaffold(
        bottomBar = {
            BottomNavigationBar(nestedNavController)
        }
    ) { padding ->
        MainNavHost(
            navController = nestedNavController,
            parentNavController = parentNavController,
            modifier = Modifier.padding(padding),
            viewModel = viewModel
        )
    }
}

@Composable
fun MainNavHost(
    navController: NavHostController,
    parentNavController: NavHostController,
    modifier: Modifier = Modifier,
    viewModel: QuizViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {

        composable(Screen.Home.route) {
            HomeScreen(
                navController = parentNavController,
                viewModel = viewModel
            )
        }
        composable(Screen.Profile.route) {
            ProfileScreen(parentNavController = parentNavController, navController = navController)
        }
        composable(Screen.Settings.route) {
            SettingsScreen(navController = navController)
        }
    }
}