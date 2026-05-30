package com.example.authorizationapp.domain.usecase

import com.example.authorizationapp.domain.repository.AuthRepository

class LogoutUseCase(
    private val repository: AuthRepository
) {
    suspend operator fun invoke() {
        repository.logout()
    }
}