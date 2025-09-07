package com.example.quizappbd.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.quizappbd.presentation.screens.AutoLogoutScreen
import com.example.quizappbd.presentation.screens.HomeScreen
import com.example.quizappbd.presentation.screens.LoginScreen
import com.example.quizappbd.presentation.screens.LogoutScreen
import com.example.quizappbd.presentation.screens.MainScreen
import com.example.quizappbd.presentation.screens.OnboardingScreen
import com.example.quizappbd.presentation.screens.ProfileScreen
import com.example.quizappbd.presentation.screens.QuizScreen
import com.example.quizappbd.presentation.screens.ResultScreen
import com.example.quizappbd.presentation.screens.SettingsScreen
import com.example.quizappbd.presentation.screens.SignUpScreen
import com.example.quizappbd.presentation.screens.SplashScreen
import com.example.quizappbd.presentation.viewmodel.QuizViewModel

@Composable
fun QuizNavGraph(navController: NavHostController) {
    val viewModel = hiltViewModel<QuizViewModel>()
    NavHost(navController = navController, startDestination = Screen.Splash.route) {
        composable(Screen.Splash.route) {
            SplashScreen(navController = navController)
        }
        composable(Screen.Onboarding.route) {
            OnboardingScreen(navController = navController)
        }
        composable(Screen.Login.route) {
            LoginScreen(navController = navController)
        }
        composable(Screen.Home.route) {
            MainScreen(parentNavController = navController, viewModel = viewModel)
        }
        composable(Screen.Quiz.route) { backStackEntry ->
            val quizId = backStackEntry.arguments?.getString("quizId")?.toIntOrNull()
            QuizScreen(viewModel = viewModel, navController = navController, quizId = quizId)
        }
        composable(Screen.Result.route) { backStackEntry ->
            ResultScreen(navController = navController, viewModel = viewModel)
        }

        composable(Screen.SignUp.route) {
            SignUpScreen(navController = navController)
        }
        composable(Screen.Logout.route) {
            LogoutScreen(navController = navController)
        }
        composable(Screen.AutoLogout.route) {
            AutoLogoutScreen(navController = navController)
        }
    }
}