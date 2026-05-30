package com.example.authorizationapp.presentation.detail

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.authorizationapp.data.AppModule
import com.example.authorizationapp.domain.usecase.GetUserByIdUseCase
import com.example.authorizationapp.domain.usecase.LogoutUseCase

class UserDetailViewModelFactory(
    private val context: Context,
    private val userId: Int
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val usersRepository = AppModule.provideUsersRepository(context)
        val authRepository = AppModule.provideAuthRepository(context)

        return UserDetailViewModel(
            userId = userId,
            getUserByIdUseCase = GetUserByIdUseCase(usersRepository),
            logoutUseCase = LogoutUseCase(authRepository)
        ) as T
    }
}