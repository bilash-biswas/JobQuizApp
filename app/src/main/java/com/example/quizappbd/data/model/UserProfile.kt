package com.example.quizappbd.data.model

import com.google.gson.annotations.SerializedName

data class UserProfile(
    val id: Int,
    val username: String,
    val email: String,
    @SerializedName("first_name")
    val firstName: String,
    @SerializedName("last_name")
    val lastName: String,
    val phone: String,
    @SerializedName("date_joined")
    val dateJoined: String
)