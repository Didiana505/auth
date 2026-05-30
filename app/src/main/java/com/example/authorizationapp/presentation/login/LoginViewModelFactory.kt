package com.example.authorizationapp.presentation.login

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.authorizationapp.data.AppModule
import com.example.authorizationapp.domain.usecase.GetSavedTokenUseCase
import com.example.authorizationapp.domain.usecase.LoginUseCase

class LoginViewModelFactory(
    private val context: Context
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val authRepository = AppModule.provideAuthRepository(context)

        return LoginViewModel(
            loginUseCase = LoginUseCase(authRepository),
            getSavedTokenUseCase = GetSavedTokenUseCase(authRepository)
        ) as T
    }
}