package com.example.authorizationapp.domain.usecase

import com.example.authorizationapp.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow

class GetSavedTokenUseCase(
    private val repository: AuthRepository
) {
    operator fun invoke(): Flow<String?> {
        return repository.getToken()
    }
}