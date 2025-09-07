package com.example.quizappbd

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.rememberNavController
import com.example.quizappbd.presentation.navigation.QuizNavGraph
import com.example.quizappbd.presentation.viewmodel.ThemeViewModel
import com.example.quizappbd.ui.theme.QuizAppBDTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val themeViewModel: ThemeViewModel = hiltViewModel()
            val isDarkMode = themeViewModel.isDarkMode
            val isFollowSystem = themeViewModel.isFollowSystem

            val darkTheme = when {
                isFollowSystem -> isSystemInDarkTheme()
                else -> isDarkMode
            }

            QuizAppBDTheme (darkTheme = darkTheme){
                val navController = rememberNavController()
                QuizNavGraph(navController = navController)
            }
        }
    }
}
