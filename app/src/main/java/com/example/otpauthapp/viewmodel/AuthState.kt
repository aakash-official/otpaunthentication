package com.example.otpauthapp.viewmodel

data class AuthState(
    val email: String = "",
    val otp: String = "",
    val isLoggedIn: Boolean = false,
    val error: String? = null,
    val sessionStartTime: Long? = null
)
