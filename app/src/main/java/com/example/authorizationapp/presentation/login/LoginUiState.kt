package com.example.authorizationapp.presentation.login

data class LoginUiState(
    val username: String = "emilys",
    val password: String = "emilyspass",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isLoggedIn: Boolean = false
)