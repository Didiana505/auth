package com.example.authorizationapp.domain.repository

import com.example.authorizationapp.domain.model.AppUser
import kotlinx.coroutines.flow.Flow

interface AuthRepository {

    suspend fun login(
        username: String,
        password: String
    ): AppUser

    fun getToken(): Flow<String?>

    suspend fun logout()
}