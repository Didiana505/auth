package com.example.authorizationapp.data.repository

import com.example.authorizationapp.data.local.TokenDataStore
import com.example.authorizationapp.data.mapper.toDomain
import com.example.authorizationapp.data.remote.DummyJsonApi
import com.example.authorizationapp.domain.model.AppUser
import com.example.authorizationapp.domain.repository.UsersRepository

class UsersRepositoryImpl(
    private val api: DummyJsonApi,
    private val tokenDataStore: TokenDataStore
) : UsersRepository {

    override suspend fun getUsers(): List<AppUser> {
        val token = tokenDataStore.getToken()
            ?: throw IllegalStateException("Пользователь не авторизован")

        return api.getUsers(token)
            .users
            .map { userDto ->
                userDto.toDomain()
            }
    }

    override suspend fun getUserById(id: Int): AppUser {
        val token = tokenDataStore.getToken()
            ?: throw IllegalStateException("Пользователь не авторизован")

        return api.getUserById(
            id = id,
            token = token
        ).toDomain()
    }
}