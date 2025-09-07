package com.example.quizappbd.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quizappbd.data.store.ThemePreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

@HiltViewModel
class ThemeViewModel @Inject constructor(
    private val themePreferences: ThemePreferences
) : ViewModel() {
    var isDarkMode by mutableStateOf(false)
        private set

    var isFollowSystem by mutableStateOf(true)
        private set

    init {
        themePreferences.darkModeFlow.onEach { isDark ->
            isDarkMode = isDark
        }
            .launchIn(viewModelScope)

        themePreferences.followSystemFlow.onEach { isFollow ->
            isFollowSystem = isFollow
        }
            .launchIn(viewModelScope)
    }

    // Renamed all functions to avoid conflicts
    fun toggleDarkMode() {
        viewModelScope.launch {
            themePreferences.setDarkMode(!isDarkMode)
        }
    }

    fun enableDarkMode(enabled: Boolean) {
        viewModelScope.launch {
            themePreferences.setDarkMode(enabled)
        }
    }

    fun toggleSystemFollow() {
        viewModelScope.launch {
            themePreferences.setFollowSystem(!isFollowSystem)
        }
    }

    fun enableSystemFollow(enabled: Boolean) {
        viewModelScope.launch {
            themePreferences.setFollowSystem(enabled)
        }
    }
}