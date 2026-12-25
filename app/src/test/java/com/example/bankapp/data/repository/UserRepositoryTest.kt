package com.example.bankapp.data.repository

import com.example.bankapp.data.api.CompanyDto
import com.example.bankapp.data.api.UserApiService
import com.example.bankapp.data.api.UserDto
import com.example.bankapp.domain.model.AccountType
import com.example.bankapp.domain.util.Resource
import com.example.bankapp.util.MainDispatcherRule
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import java.io.IOException

class UserRepositoryTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val apiService: UserApiService = mockk()
    private lateinit var repository: UserRepositoryImpl

    @Before
    fun setUp() {
        repository = UserRepositoryImpl(apiService)
    }

    @Test
    fun `fetchCustomerInfo returns Success when API returns user list`() = runTest {
        val mockUserDto = UserDto(
            id = 1,
            name = "Arun Patil",
            username = "Patil",
            email = "Arun@Patil.com",
            phone = "8169101091",
            website = "Arunwebsite.org",
            company = CompanyDto(name = "Nisum")
        )

        coEvery { apiService.getUsers() } returns listOf(mockUserDto)

        val result = repository.fetchCustomerInfo()

        assertTrue(result is Resource.Success)
        val user = (result as Resource.Success).data
        assertEquals("Arun Patil", user.name)
        assertEquals("Patil", user.username)
        assertEquals("Arun@Patil.com", user.email)
    }

    @Test
    fun `fetchCustomerInfo returns Error when API throws IOException`() = runTest {
        coEvery { apiService.getUsers() } throws IOException("Network Timeout")

        val result = repository.fetchCustomerInfo()

        assertTrue(result is Resource.Error)
        val error = result as Resource.Error
        assertEquals("Network Timeout", error.message)
    }

    @Test
    fun `getMockBankingAccounts returns three valid accounts`() {
        val accounts = repository.getMockBankingAccounts()

        assertEquals(3, accounts.size)
        assertEquals(AccountType.CURRENT, accounts[0].type)
        assertEquals("**** 1234", accounts[0].maskedNumber)
        assertEquals("5,250.00", accounts[0].balance)

        assertEquals(AccountType.SAVINGS, accounts[1].type)
        assertEquals("**** 5678", accounts[1].maskedNumber)
        assertEquals("12,750.00", accounts[1].balance)

        assertEquals(AccountType.CREDIT_CARD, accounts[2].type)
        assertEquals("**** 9012", accounts[2].maskedNumber)
        assertEquals("1,200.00", accounts[2].balance)
    }

    @Test
    fun `authenticate returns true for correct credentials and false for invalid ones`() {
        assertTrue(repository.authenticate("testuser", "Password123"))
        assertTrue(repository.authenticate("TESTUSER", "Password123"))
        assertFalse(repository.authenticate("testuser", "wrongpass"))
        assertFalse(repository.authenticate("unknown", "Password123"))
    }
}
