package com.example.authorizationapp.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.authorizationapp.domain.model.AppUser
import com.example.authorizationapp.domain.usecase.GetUserByIdUseCase
import com.example.authorizationapp.domain.usecase.LogoutUseCase
import com.example.authorizationapp.presentation.common.UiState
import io.ktor.client.plugins.ResponseException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.IOException

class UserDetailViewModel(
    private val userId: Int,
    private val getUserByIdUseCase: GetUserByIdUseCase,
    private val logoutUseCase: LogoutUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<UiState<AppUser>>(UiState.Loading)
    val state: StateFlow<UiState<AppUser>> = _state.asStateFlow()

    private val _isLoggedOut = MutableStateFlow(false)
    val isLoggedOut: StateFlow<Boolean> = _isLoggedOut.asStateFlow()

    init {
        loadUser()
    }

    fun loadUser() {
        viewModelScope.launch {
            _state.value = UiState.Loading

            try {
                val user = getUserByIdUseCase(userId)
                _state.value = UiState.Success(user)
            } catch (e: ResponseException) {
                _state.value = UiState.Error("HTTP ${e.response.status.value}")
            } catch (e: IOException) {
                _state.value = UiState.Error("Нет соединения с интернетом")
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message ?: "Ошибка загрузки пользователя")
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            logoutUseCase()
            _isLoggedOut.value = true
        }
    }
}