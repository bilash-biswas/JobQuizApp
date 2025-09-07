package com.example.quizappbd.presentation.screens

import android.util.Log
import android.window.SplashScreen
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.quizappbd.data.model.UserAuthState
import com.example.quizappbd.presentation.navigation.Screen
import com.example.quizappbd.presentation.viewmodel.AuthStateViewModel
import com.example.quizappbd.utils.Constants
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavController) {
    val viewModel: AuthStateViewModel = hiltViewModel()
    val authState by viewModel.authState.collectAsState()

    LaunchedEffect(Unit) {
        delay(Constants.SPLASH_DELAY)

        // Force check auth state to ensure it's updated
        viewModel.checkAuthState()
    }
    LaunchedEffect(authState) {
        when(authState) {
            UserAuthState.Authenticated -> {
                navController.navigate(Screen.Home.route) {
                    popUpTo(Screen.Splash.route) { inclusive = true }
                }
            }
            UserAuthState.NewUser -> {
                navController.navigate(Screen.Onboarding.route) {
                    popUpTo(Screen.Splash.route) { inclusive = true }
                }
            }
            UserAuthState.Unauthenticated -> {
                navController.navigate(Screen.Login.route) {
                    popUpTo(Screen.Splash.route) { inclusive = true }
                }
            }
            UserAuthState.Unknown -> viewModel.checkAuthState()
        }
    }

    Box(
        modifier = Modifier.fillMaxSize().background(
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
        ),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = "Job Quiz BD",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )
    }
}