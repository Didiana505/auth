package com.example.authorizationapp.presentation.users

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.authorizationapp.domain.model.AppUser
import com.example.authorizationapp.domain.usecase.GetUsersUseCase
import com.example.authorizationapp.presentation.common.UiState
import io.ktor.client.plugins.ResponseException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.IOException

class UsersListViewModel(
    private val getUsersUseCase: GetUsersUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<UiState<List<AppUser>>>(UiState.Loading)
    val state: StateFlow<UiState<List<AppUser>>> = _state.asStateFlow()

    init {
        loadUsers()
    }

    fun loadUsers() {
        viewModelScope.launch {
            _state.value = UiState.Loading

            try {
                val users = getUsersUseCase()
                _state.value = UiState.Success(users)
            } catch (e: ResponseException) {
                _state.value = UiState.Error("HTTP ${e.response.status.value}")
            } catch (e: IOException) {
                _state.value = UiState.Error("Нет соединения с интернетом")
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message ?: "Ошибка загрузки пользователей")
            }
        }
    }
}