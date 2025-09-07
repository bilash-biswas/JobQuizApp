package com.example.quizappbd.data.model

data class SignUpResponse(
    val user: User,
    val token: String,
    val message: String
)