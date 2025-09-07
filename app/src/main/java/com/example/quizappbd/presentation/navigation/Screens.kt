package com.example.quizappbd.presentation.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Onboarding : Screen("onboarding")
    object Login : Screen("login")
    object Home : Screen("home")
    object Quiz : Screen("quiz/{question}") {
        fun createRoute(quizId: Int) = "quiz/$quizId"
    }
    object Result : Screen("result/{quizId}") {
        fun createRoute(quizId: Int) = "result/$quizId"
    }
    object Profile : Screen("profile")
    object Settings : Screen("settings")
    object Logout : Screen("logout")
    object AutoLogout : Screen("auto_logout")
    object SignUp : Screen("signup")
}