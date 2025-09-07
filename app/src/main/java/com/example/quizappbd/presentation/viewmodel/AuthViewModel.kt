package com.example.quizappbd.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quizappbd.data.model.LoginResponse
import com.example.quizappbd.data.model.LogoutResponse
import com.example.quizappbd.data.model.SignUpResponse
import com.example.quizappbd.data.model.UserProfile
import com.example.quizappbd.domain.repository.QuizRepository
import com.example.quizappbd.utils.TokenManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.example.quizappbd.domain.model.Result

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val repository: QuizRepository,
    private val tokenManager: TokenManager
) : ViewModel() {

    private val _loginState = MutableStateFlow<Result<LoginResponse>?>(null)
    val loginState: StateFlow<Result<LoginResponse>?> = _loginState.asStateFlow()

    private val _signupState = MutableStateFlow<Result<SignUpResponse>?>(null)
    val signupState: StateFlow<Result<SignUpResponse>?> = _signupState.asStateFlow()

    private val _logoutState = MutableStateFlow<Result<LogoutResponse>?>(null)
    val logoutState: StateFlow<Result<LogoutResponse>?> = _logoutState.asStateFlow()

    private val _profileState = MutableStateFlow<Result<UserProfile>?>(null)
    val profileState: StateFlow<Result<UserProfile>?> = _profileState.asStateFlow()

    fun login(username: String, password: String) {
        viewModelScope.launch {
            _loginState.value = Result.Loading
            _loginState.value = repository.login(username, password)
        }
    }

    fun signUp(fullName: String, username: String, email: String, phone: String, password: String) {
        viewModelScope.launch {
            _signupState.value = Result.Loading
            _signupState.value = repository.signUp(fullName, username, email, phone, password)
        }
    }

    fun logout() {
        viewModelScope.launch {
            _logoutState.value = Result.Loading
            _logoutState.value = repository.logout()
        }
    }

    fun getProfile() {
        viewModelScope.launch {
            _profileState.value = Result.Loading
            _profileState.value = repository.getProfile()
        }
    }

    fun isUserLoggedIn(): Boolean {
        return tokenManager.getToken() != null
    }

    fun resetLoginState() {
        _loginState.value = null
    }

    fun resetSignupState() {
        _signupState.value = null
    }

    fun resetLogoutState() {
        _logoutState.value = null
    }

    fun resetProfileState() {
        _profileState.value = null
    }
}