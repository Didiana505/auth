package com.example.authorizationapp.data.mapper

import com.example.authorizationapp.data.remote.dto.LoginResponseDto
import com.example.authorizationapp.data.remote.dto.UserDto
import com.example.authorizationapp.domain.model.AppUser

fun UserDto.toDomain(): AppUser {
    return AppUser(
        id = id,
        firstName = firstName,
        lastName = lastName,
        username = username,
        email = email,
        image = image
    )
}

fun LoginResponseDto.toDomain(): AppUser {
    return AppUser(
        id = id,
        firstName = firstName,
        lastName = lastName,
        username = username,
        email = email,
        image = image
    )
}