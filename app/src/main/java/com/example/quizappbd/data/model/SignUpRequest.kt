package com.example.quizappbd.data.model

import com.google.gson.annotations.SerializedName

data class SignUpRequest(
    val username: String,
    val email: String,
    @SerializedName("first_name")
    val firstName: String,
    @SerializedName("last_name")
    val lastName: String? = "",
    val phone : String,
    val password: String,
    @SerializedName("confirm_password")
    val confirmPassword: String
)