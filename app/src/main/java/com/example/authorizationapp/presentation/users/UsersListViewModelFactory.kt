package com.example.authorizationapp.presentation.users

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.authorizationapp.data.AppModule
import com.example.authorizationapp.domain.usecase.GetUsersUseCase

class UsersListViewModelFactory(
    private val context: Context
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val usersRepository = AppModule.provideUsersRepository(context)

        return UsersListViewModel(
            getUsersUseCase = GetUsersUseCase(usersRepository)
        ) as T
    }
}