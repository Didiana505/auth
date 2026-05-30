package com.example.authorizationapp.domain.repository

import com.example.authorizationapp.domain.model.AppUser

interface UsersRepository {

    suspend fun getUsers(): List<AppUser>

    suspend fun getUserById(id: Int): AppUser
}