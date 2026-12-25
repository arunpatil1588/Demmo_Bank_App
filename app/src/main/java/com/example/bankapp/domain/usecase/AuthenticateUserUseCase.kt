package com.example.bankapp.domain.usecase

import com.example.bankapp.domain.repository.UserRepository

sealed class AuthResult {
    object Success : AuthResult()
    data class Error(val message: String) : AuthResult()
}

class AuthenticateUserUseCase(
    private val userRepository: UserRepository
) {
    operator fun invoke(username: String, password: String): AuthResult {
        val trimmedUsername = username.trim()
        val trimmedPassword = password.trim()

        if (trimmedUsername.isEmpty() || trimmedPassword.isEmpty()) {
            return AuthResult.Error("Username and password are required.")
        }

        val isSuccess = userRepository.authenticate(trimmedUsername, trimmedPassword)
        return if (isSuccess) {
            AuthResult.Success
        } else {
            AuthResult.Error("Invalid credentials. Try testuser / Password123")
        }
    }
}
