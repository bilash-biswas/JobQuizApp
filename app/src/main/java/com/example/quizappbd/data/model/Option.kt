package com.example.quizappbd.data.model

import com.google.gson.annotations.SerializedName

data class Option(
    val id: Int,
    val text: String,
    @SerializedName("is_correct")
    val isCorrect: Boolean
)