package com.example.authorizationapp.data.remote.dto

data class LoginRequestDto(
    val username: String,
    val password: String,
    val expiresInMins: Int = 30
)

data class LoginResponseDto(
    val id: Int,
    val username: String,
    val email: String,
    val firstName: String,
    val lastName: String,
    val gender: String? = null,
    val image: String,
    val accessToken: String? = null,
    val token: String? = null,
    val refreshToken: String? = null
)