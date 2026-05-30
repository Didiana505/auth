package com.example.authorizationapp.domain.usecase

import com.example.authorizationapp.domain.model.AppUser
import com.example.authorizationapp.domain.repository.AuthRepository

class LoginUseCase(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(
        username: String,
        password: String
    ): AppUser {
        return repository.login(
            username = username,
            password = password
        )
    }
}