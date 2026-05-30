package com.example.authorizationapp.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.authorizationapp.domain.usecase.GetSavedTokenUseCase
import com.example.authorizationapp.domain.usecase.LoginUseCase
import io.ktor.client.plugins.ClientRequestException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.IOException

class LoginViewModel(
    private val loginUseCase: LoginUseCase,
    private val getSavedTokenUseCase: GetSavedTokenUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(LoginUiState())
    val state: StateFlow<LoginUiState> = _state.asStateFlow()

    init {
        checkSavedToken()
    }

    private fun checkSavedToken() {
        viewModelScope.launch {
            val token = getSavedTokenUseCase().first()

            if (!token.isNullOrBlank()) {
                _state.update {
                    it.copy(isLoggedIn = true)
                }
            }
        }
    }

    fun onUsernameChange(value: String) {
        _state.update {
            it.copy(
                username = value,
                errorMessage = null
            )
        }
    }

    fun onPasswordChange(value: String) {
        _state.update {
            it.copy(
                password = value,
                errorMessage = null
            )
        }
    }

    fun login() {
        val username = _state.value.username.trim()
        val password = _state.value.password

        if (username.isBlank() || password.isBlank()) {
            _state.update {
                it.copy(errorMessage = "Введите логин и пароль")
            }
            return
        }

        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true,
                    errorMessage = null
                )
            }

            try {
                loginUseCase(
                    username = username,
                    password = password
                )

                _state.update {
                    it.copy(
                        isLoading = false,
                        isLoggedIn = true
                    )
                }
            } catch (e: ClientRequestException) {
                _state.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "Неверные данные для входа"
                    )
                }
            } catch (e: IOException) {
                _state.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "Нет соединения с интернетом"
                    )
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = e.message ?: "Ошибка авторизации"
                    )
                }
            }
        }
    }
}