package com.example.quizappbd.data.store

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.themeDataStore: DataStore<Preferences> by preferencesDataStore(name = "theme_preferences")

class ThemePreferences(private val context: Context) {
    companion object {
        private val DARK_MODE_KEY = booleanPreferencesKey("dark_theme")
        private val FOLLOW_SYSTEM_KEY = booleanPreferencesKey("follow_system")
    }

    val darkModeFlow: Flow<Boolean> = context.themeDataStore.data.map { preferences ->
        preferences[DARK_MODE_KEY] ?: false
    }

    val followSystemFlow: Flow<Boolean> = context.themeDataStore.data.map { preferences ->
        preferences[FOLLOW_SYSTEM_KEY] ?: true
    }

    suspend fun setDarkMode(isDarkMode: Boolean) {
        context.themeDataStore.edit { preferences ->
            preferences[DARK_MODE_KEY] = isDarkMode
        }
    }

    suspend fun setFollowSystem(isFollowSystem: Boolean) {
        context.themeDataStore.edit { preferences ->
            preferences[FOLLOW_SYSTEM_KEY] = isFollowSystem
        }
    }
}