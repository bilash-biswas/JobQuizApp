package com.example.quizappbd.domain.repository

import com.example.quizappbd.data.model.LoginResponse
import com.example.quizappbd.data.model.LogoutResponse
import com.example.quizappbd.data.model.Question
import com.example.quizappbd.data.model.Quiz
import com.example.quizappbd.data.model.QuizResult
import com.example.quizappbd.data.model.SignUpResponse
import com.example.quizappbd.data.model.UserAnswer
import com.example.quizappbd.data.model.UserProfile
import com.example.quizappbd.domain.model.Result

interface QuizRepository {
    suspend fun login(username: String, password: String) : Result<LoginResponse>
    suspend fun signUp(fullName: String, username: String, email: String, phone: String, password: String) : Result<SignUpResponse>
    suspend fun logout(): Result<LogoutResponse>
    suspend fun getProfile(): Result<UserProfile>
    suspend fun getQuizzes() : Result<List<Quiz>>
    suspend fun submitQuiz(quizId: Int, answers: List<UserAnswer>): Result<QuizResult>
}