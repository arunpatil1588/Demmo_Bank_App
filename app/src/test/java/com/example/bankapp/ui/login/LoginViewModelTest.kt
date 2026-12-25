package com.example.bankapp.ui.login

import com.example.bankapp.domain.repository.UserRepository
import com.example.bankapp.domain.usecase.AuthenticateUserUseCase
import com.example.bankapp.util.MainDispatcherRule
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class LoginViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val userRepository: UserRepository = mockk()
    private lateinit var authenticateUserUseCase: AuthenticateUserUseCase
    private lateinit var viewModel: LoginViewModel

    @Before
    fun setUp() {
        authenticateUserUseCase = AuthenticateUserUseCase(userRepository)
        viewModel = LoginViewModel(authenticateUserUseCase)
    }

    @Test
    fun `when username and password input changes, state updates correctly`() {
        viewModel.onUsernameChanged("testuser")
        viewModel.onPasswordChanged("Password123")

        val state = viewModel.uiState.value
        assertEquals("testuser", state.usernameInput)
        assertEquals("Password123", state.passwordInput)
        assertNull(state.errorMessage)
    }

    @Test
    fun `login with empty credentials produces validation error`() {
        viewModel.onUsernameChanged("")
        viewModel.onPasswordChanged("")
        viewModel.onLoginClicked()

        val state = viewModel.uiState.value
        assertFalse(state.isLoginSuccess)
        assertEquals("Username and password are required.", state.errorMessage)
    }

    @Test
    fun `login with invalid credentials produces error state`() {
        every { userRepository.authenticate("wronguser", "wrongpass") } returns false

        viewModel.onUsernameChanged("wronguser")
        viewModel.onPasswordChanged("wrongpass")
        viewModel.onLoginClicked()

        val state = viewModel.uiState.value
        assertFalse(state.isLoginSuccess)
        assertEquals("Invalid credentials. Try testuser / Password123", state.errorMessage)
        verify { userRepository.authenticate("wronguser", "wrongpass") }
    }

    @Test
    fun `login with valid credentials succeeds`() {
        every { userRepository.authenticate("testuser", "Password123") } returns true

        viewModel.onUsernameChanged("testuser")
        viewModel.onPasswordChanged("Password123")
        viewModel.onLoginClicked()

        val state = viewModel.uiState.value
        assertTrue(state.isLoginSuccess)
        assertNull(state.errorMessage)
        verify { userRepository.authenticate("testuser", "Password123") }
    }
}
