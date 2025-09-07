package com.example.quizappbd.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.example.quizappbd.data.model.UserAuthState
import com.example.quizappbd.utils.TokenManager
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow


@HiltViewModel
class AuthStateViewModel @Inject constructor(
    private val tokenManager: TokenManager
) : ViewModel() {
    private val _authState = MutableStateFlow<UserAuthState>(UserAuthState.Unknown)
    val authState: StateFlow<UserAuthState> = _authState.asStateFlow()

    init {
        checkAuthState()
    }

    fun checkAuthState() {
        when {
            tokenManager.hasToken() -> {
                _authState.value = UserAuthState.Authenticated
            }
            tokenManager.isFirstTimeUser() -> {
                _authState.value = UserAuthState.NewUser
            }
            tokenManager.hasLoggedOut() -> {
                _authState.value = UserAuthState.Unauthenticated
                tokenManager.resetLogoutFlag()
            }
            else -> {
                _authState.value = UserAuthState.Unauthenticated
            }
        }
    }

    fun userAuthenticated() {
        tokenManager.markAsReturningUser()
        _authState.value = UserAuthState.Authenticated
    }

    fun userLoggedOut() {
        tokenManager.clearToken()
        _authState.value = UserAuthState.Unauthenticated
    }
}