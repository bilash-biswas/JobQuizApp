package com.example.quizappbd.utils

import android.content.Context
import javax.inject.Inject
import androidx.core.content.edit

// utils/TokenManager.kt
class TokenManager @Inject constructor(
    context: Context
) {
    private val prefs = context.getSharedPreferences("auth_prefs", Context.MODE_PRIVATE)

    companion object {
        private const val AUTH_TOKEN_KEY = "auth_token"
        private const val IS_FIRST_TIME_KEY = "is_first_time"
        private const val USER_LOGGED_OUT_KEY = "user_logged_out"
    }

    fun saveToken(token: String) {
        prefs.edit {
            putString(AUTH_TOKEN_KEY, token)
            putBoolean(IS_FIRST_TIME_KEY, false)
            putBoolean(USER_LOGGED_OUT_KEY, false)
        }
    }

    fun getToken(): String? = prefs.getString(AUTH_TOKEN_KEY, null)

    fun clearToken() {
        prefs.edit {
            remove(AUTH_TOKEN_KEY)
            putBoolean(USER_LOGGED_OUT_KEY, true)
        }
    }

    fun isFirstTimeUser(): Boolean {
        return prefs.getBoolean(IS_FIRST_TIME_KEY, true)
    }

    fun markAsReturningUser() {
        prefs.edit { putBoolean(IS_FIRST_TIME_KEY, false) }
    }

    fun hasLoggedOut(): Boolean {
        return prefs.getBoolean(USER_LOGGED_OUT_KEY, false)
    }

    fun resetLogoutFlag() {
        prefs.edit { putBoolean(USER_LOGGED_OUT_KEY, false) }
    }

    fun hasToken(): Boolean = getToken() != null
}