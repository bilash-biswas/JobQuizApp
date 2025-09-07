package com.example.quizappbd.data.model

import com.google.gson.annotations.SerializedName

data class UserAnswer(
    @SerializedName("question_id")
    val questionId: Int,
    @SerializedName("selected_option_id")
    val selectedOptionId: Int
)