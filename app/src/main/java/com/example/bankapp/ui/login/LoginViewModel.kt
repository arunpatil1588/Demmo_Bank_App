package com.example.bankapp.ui.login

import androidx.lifecycle.ViewModel
import com.example.bankapp.domain.usecase.AuthResult
import com.example.bankapp.domain.usecase.AuthenticateUserUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class LoginViewModel(
    private val authenticateUserUseCase: AuthenticateUserUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginState())
    val uiState: StateFlow<LoginState> = _uiState.asStateFlow()

    fun onUsernameChanged(newUsername: String) {
        _uiState.update {
            it.copy(
                usernameInput = newUsername,
                errorMessage = null
            )
        }
    }

    fun onPasswordChanged(newPassword: String) {
        _uiState.update {
            it.copy(
                passwordInput = newPassword,
                errorMessage = null
            )
        }
    }

    fun togglePasswordVisibility() {
        _uiState.update {
            it.copy(isPasswordVisible = !it.isPasswordVisible)
        }
    }

    fun onLoginClicked() {
        val username = _uiState.value.usernameInput
        val password = _uiState.value.passwordInput

        _uiState.update { it.copy(isLoading = true, errorMessage = null) }

        when (val result = authenticateUserUseCase(username, password)) {
            is AuthResult.Success -> {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        isLoginSuccess = true,
                        errorMessage = null
                    )
                }
            }
            is AuthResult.Error -> {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        isLoginSuccess = false,
                        errorMessage = result.message
                    )
                }
            }
        }
    }

    fun resetLoginSuccessState() {
        _uiState.update { it.copy(isLoginSuccess = false) }
    }
}
