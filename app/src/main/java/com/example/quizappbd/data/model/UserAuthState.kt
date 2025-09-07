package com.example.quizappbd.data.model

sealed class UserAuthState {
    object Unknown : UserAuthState()
    object Authenticated : UserAuthState()
    object Unauthenticated : UserAuthState()
    object NewUser : UserAuthState()
}