package com.example.authorizationapp.data

import android.content.Context
import com.example.authorizationapp.data.local.TokenDataStore
import com.example.authorizationapp.data.remote.DummyJsonApi
import com.example.authorizationapp.data.repository.AuthRepositoryImpl
import com.example.authorizationapp.data.repository.UsersRepositoryImpl
import com.example.authorizationapp.domain.repository.AuthRepository
import com.example.authorizationapp.domain.repository.UsersRepository
import io.ktor.client.HttpClient
import io.ktor.client.engine.android.Android
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.DEFAULT
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.gson.gson

object AppModule {

    private val client = HttpClient(Android) {
        expectSuccess = true

        install(ContentNegotiation) {
            gson()
        }

        install(Logging) {
            logger = Logger.DEFAULT
            level = LogLevel.INFO
        }

        install(HttpTimeout) {
            requestTimeoutMillis = 15_000
            connectTimeoutMillis = 15_000
            socketTimeoutMillis = 15_000
        }
    }

    private val api = DummyJsonApi(client)

    fun provideTokenDataStore(context: Context): TokenDataStore {
        return TokenDataStore(context.applicationContext)
    }

    fun provideAuthRepository(context: Context): AuthRepository {
        return AuthRepositoryImpl(
            api = api,
            tokenDataStore = provideTokenDataStore(context)
        )
    }

    fun provideUsersRepository(context: Context): UsersRepository {
        return UsersRepositoryImpl(
            api = api,
            tokenDataStore = provideTokenDataStore(context)
        )
    }
}