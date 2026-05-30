package com.example.authorizationapp.data.remote.dto

data class UsersResponseDto(
    val users: List<UserDto> = emptyList(),
    val total: Int = 0,
    val skip: Int = 0,
    val limit: Int = 0
)

data class UserDto(
    val id: Int,
    val firstName: String,
    val lastName: String,
    val maidenName: String? = null,
    val age: Int? = null,
    val gender: String? = null,
    val email: String,
    val phone: String? = null,
    val username: String,
    val image: String
)