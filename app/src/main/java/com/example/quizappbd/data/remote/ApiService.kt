package com.example.quizappbd.data.remote

import com.example.quizappbd.data.model.LoginRequest
import com.example.quizappbd.data.model.LoginResponse
import com.example.quizappbd.data.model.LogoutResponse
import com.example.quizappbd.data.model.Question
import com.example.quizappbd.data.model.Quiz
import com.example.quizappbd.data.model.QuizResult
import com.example.quizappbd.data.model.QuizSubmission
import com.example.quizappbd.data.model.SignUpRequest
import com.example.quizappbd.data.model.SignUpResponse
import com.example.quizappbd.data.model.UserProfile
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {

    @POST("signup/")
    suspend fun signUp(@Body request: SignUpRequest) : SignUpResponse
    @POST("login/")
    suspend fun login(@Body request: LoginRequest): LoginResponse

    @POST("logout/")
    suspend fun logout(@Header("Authorization") token: String) : LogoutResponse

    @GET("profile/")
    suspend fun getProfile(@Header("Authorization") token: String) : UserProfile

    @GET("quizzes/")
    suspend fun getQuizzes(@Header("Authorization") token: String) : List<Quiz>

    @POST("quizzes/{quizId}/submit/")
    suspend fun submitQuiz(
        @Header("Authorization") token: String,
        @Path("quizId") quizId: Int,
        @Body submission: QuizSubmission
    ) : QuizResult
}