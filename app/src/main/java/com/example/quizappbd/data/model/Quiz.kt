package com.example.quizappbd.data.model

import com.google.gson.annotations.SerializedName

data class Quiz(
    val id: Int,
    val title: String,
    val category: String,
    val description: String,
    @SerializedName("time_limit_minutes")
    val timeLimitMinutes: Int,
    @SerializedName("questions_count")
    val totalQuestions: Int,
    val questions: List<Question> = emptyList()
)