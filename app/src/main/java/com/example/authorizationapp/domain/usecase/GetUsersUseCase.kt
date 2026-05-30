package com.example.authorizationapp.domain.usecase

import com.example.authorizationapp.domain.model.AppUser
import com.example.authorizationapp.domain.repository.UsersRepository

class GetUsersUseCase(
    private val repository: UsersRepository
) {
    suspend operator fun invoke(): List<AppUser> {
        return repository.getUsers()
    }
}