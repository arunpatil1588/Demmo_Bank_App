package com.example.bankapp.ui.home

import com.example.bankapp.domain.model.Account
import com.example.bankapp.domain.model.AccountType
import com.example.bankapp.domain.model.User
import com.example.bankapp.domain.usecase.CustomerSummary
import com.example.bankapp.domain.usecase.GetCustomerProfileUseCase
import com.example.bankapp.domain.util.Resource
import com.example.bankapp.util.MainDispatcherRule
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class HomeViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val getCustomerProfileUseCase: GetCustomerProfileUseCase = mockk()
    private lateinit var viewModel: HomeViewModel

    private val testUser = User(
        id = 1,
        name = "Arun Patil",
        username = "Patil",
        email = "Arun@Patil.com",
        phone = "12345678",
        website = "example.com",
        companyName = "Demmo Bank"
    )

    private val testAccounts = listOf(
        Account("1", AccountType.CURRENT, "**** 1234", "5,250.00", 5250.0),
        Account("2", AccountType.SAVINGS, "**** 5678", "12,750.00", 12750.0)
    )

    @Before
    fun setUp() {
        coEvery { getCustomerProfileUseCase() } returns Resource.Success(
            CustomerSummary(user = testUser, accounts = testAccounts)
        )
    }

    @Test
    fun `when init loads data successfully, uiState contains user and accounts`() = runTest {
        viewModel = HomeViewModel(getCustomerProfileUseCase)

        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertNull(state.errorMessage)
        assertEquals("Arun Patil", state.user?.name)
        assertEquals(2, state.accounts.size)
    }

    @Test
    fun `when init loads data with error, uiState contains error message`() = runTest {
        coEvery { getCustomerProfileUseCase() } returns Resource.Error("API Network Error")

        viewModel = HomeViewModel(getCustomerProfileUseCase)

        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertEquals("API Network Error", state.errorMessage)
        assertNull(state.user)
        assertEquals(0, state.accounts.size)
    }
}
