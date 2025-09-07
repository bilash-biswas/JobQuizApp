package com.example.quizappbd.data.repository

import android.util.Log
import com.example.quizappbd.data.model.LoginRequest
import com.example.quizappbd.data.model.LoginResponse
import com.example.quizappbd.data.model.LogoutResponse
import com.example.quizappbd.data.model.Question
import com.example.quizappbd.data.model.Quiz
import com.example.quizappbd.data.model.QuizResult
import com.example.quizappbd.data.model.QuizSubmission
import com.example.quizappbd.data.model.SignUpRequest
import com.example.quizappbd.data.model.SignUpResponse
import com.example.quizappbd.data.model.UserAnswer
import com.example.quizappbd.data.model.UserProfile
import com.example.quizappbd.data.remote.ApiService
import com.example.quizappbd.domain.repository.QuizRepository
import com.example.quizappbd.domain.model.Result
import com.example.quizappbd.utils.TokenManager
import javax.inject.Inject

class QuizRepositoryImpl @Inject constructor(
    private val apiService: ApiService,
    private val tokenManager: TokenManager
): QuizRepository{
    private fun getAuthToken(): String {
        return "Token ${tokenManager.getToken()}"
    }
    override suspend fun login(
        username: String,
        password: String
    ): Result<LoginResponse> {
        return try {
            val response = apiService.login(LoginRequest(username, password))
            tokenManager.saveToken(response.token)
            Result.Success(response)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Login Failed")
        }
    }

    override suspend fun signUp(
        fullName: String,
        username: String,
        email: String,
        phone: String,
        password: String
    ): Result<SignUpResponse> {
        return try {
            val response = apiService.signUp(SignUpRequest(
                username = username,
                email = email,
                firstName = fullName,
                phone = phone,
                password = password,
                confirmPassword = password
            ))
            tokenManager.saveToken(response.token)
            Result.Success(response)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Sign Up Failed")
        }
    }

    override suspend fun logout(): Result<LogoutResponse> {
        return try {
            val token = getAuthToken()
            val response = apiService.logout(token)
            tokenManager.clearToken()
            Result.Success(response)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Logout Failed")
        }
    }

    override suspend fun getProfile(): Result<UserProfile> {
        return try {
            val token = getAuthToken()
            val response = apiService.getProfile(token)
            Log.d("Profile", response.toString())
            Result.Success(response)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Failed to fetch profile")
        }
    }

    override suspend fun getQuizzes(): Result<List<Quiz>> {
        return try {
            val token = getAuthToken()
            val response = apiService.getQuizzes(token)
            Log.d("Quizzes", response.toString())
            Result.Success(response)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Failed to fetch quizzes")
        }
    }

    override suspend fun submitQuiz(
        quizId: Int,
        answers: List<UserAnswer>
    ): Result<QuizResult> {
        return try {
            val token = getAuthToken()
            val response = apiService.submitQuiz(token, quizId, QuizSubmission(answers))
            Log.d("Quizzes", response.toString())
            Result.Success(response)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Failed to submit quiz")
        }
    }

    fun getUserStatus(): UserStatus {
        return when {
            tokenManager.isFirstTimeUser() -> UserStatus.NEW_USER
            tokenManager.hasLoggedOut() -> UserStatus.RETURNING_LOGGED_OUT
            tokenManager.hasToken() -> UserStatus.LOGGED_IN
            else -> UserStatus.RETURNING_LOGGED_OUT
        }
    }
}

enum class UserStatus {
    NEW_USER,
    RETURNING_LOGGED_OUT,
    LOGGED_IN
}