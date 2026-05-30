package com.example.authorizationapp.data.repository

import com.example.authorizationapp.data.local.TokenDataStore
import com.example.authorizationapp.data.mapper.toDomain
import com.example.authorizationapp.data.remote.DummyJsonApi
import com.example.authorizationapp.domain.model.AppUser
import com.example.authorizationapp.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow

class AuthRepositoryImpl(
    private val api: DummyJsonApi,
    private val tokenDataStore: TokenDataStore
) : AuthRepository {

    override suspend fun login(
        username: String,
        password: String
    ): AppUser {
        val response = api.login(
            username = username,
            password = password
        )

        val token = response.accessToken
            ?: response.token
            ?: throw IllegalStateException("Токен не найден в ответе сервера")

        tokenDataStore.saveToken(token)

        return response.toDomain()
    }

    override fun getToken(): Flow<String?> {
        return tokenDataStore.tokenFlow
    }

    override suspend fun logout() {
        tokenDataStore.clearToken()
    }
}