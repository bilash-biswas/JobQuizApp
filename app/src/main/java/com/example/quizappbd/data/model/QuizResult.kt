package com.example.quizappbd.data.model

import com.google.gson.annotations.SerializedName

data class QuizResult(
    val score: Int,
    @SerializedName("total_questions")
    val totalQuestions: Int,
    val message: String
)