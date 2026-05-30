package com.example.authorizationapp.domain.usecase

import com.example.authorizationapp.domain.model.AppUser
import com.example.authorizationapp.domain.repository.UsersRepository

class GetUserByIdUseCase(
    private val repository: UsersRepository
) {
    suspend operator fun invoke(id: Int): AppUser {
        return repository.getUserById(id)
    }
}