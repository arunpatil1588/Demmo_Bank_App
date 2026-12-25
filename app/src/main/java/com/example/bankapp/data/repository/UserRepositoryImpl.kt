package com.example.bankapp.data.repository

import com.example.bankapp.data.api.UserApiService
import com.example.bankapp.data.api.UserDto
import com.example.bankapp.domain.model.Account
import com.example.bankapp.domain.model.AccountType
import com.example.bankapp.domain.model.Transaction
import com.example.bankapp.domain.model.User
import com.example.bankapp.domain.repository.UserRepository
import com.example.bankapp.domain.util.Resource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class UserRepositoryImpl(
    private val apiService: UserApiService
) : UserRepository {

    override suspend fun fetchCustomerInfo(): Resource<User> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.getUsers()
            if (response.isNotEmpty()) {
                val firstUser = response.first().toDomainUser()
                Resource.Success(firstUser)
            } else {
                Resource.Error("No user profile found from network API.")
            }
        } catch (e: Exception) {
            Resource.Error(
                message = e.localizedMessage ?: "Failed to connect to JSONPlaceholder API. Please check network connection.",
                throwable = e
            )
        }
    }

    override fun getMockBankingAccounts(): List<Account> {
        return listOf(
            Account(
                id = "acc_001",
                type = AccountType.CURRENT,
                maskedNumber = "**** 1234",
                balance = "5,250.00",
                rawBalance = 5250.00,
                transactions = listOf(
                    Transaction("tx1", "Salary Deposit", "12 Oct 2024", "+3,500.00", true),
                    Transaction("tx2", "Supermarket Groceries", "10 Oct 2024", "-84.50", false),
                    Transaction("tx3", "Electric & Gas Bill", "05 Oct 2024", "-120.00", false),
                    Transaction("tx4", "Coffee Shop", "02 Oct 2024", "-4.20", false)
                )
            ),
            Account(
                id = "acc_002",
                type = AccountType.SAVINGS,
                maskedNumber = "**** 5678",
                balance = "12,750.00",
                rawBalance = 12750.00,
                transactions = listOf(
                    Transaction("tx5", "Monthly Savings Transfer", "01 Oct 2024", "+500.00", true),
                    Transaction("tx6", "Quarterly Interest Earned", "28 Sep 2024", "+45.20", true)
                )
            ),
            Account(
                id = "acc_003",
                type = AccountType.CREDIT_CARD,
                maskedNumber = "**** 9012",
                balance = "1,200.00",
                rawBalance = 1200.00,
                transactions = listOf(
                    Transaction("tx7", "Flight Booking", "15 Oct 2024", "-350.00", false),
                    Transaction("tx8", "Online Electronics Purchase", "11 Oct 2024", "-149.99", false),
                    Transaction("tx9", "Monthly Card Payment", "01 Oct 2024", "+200.00", true)
                )
            )
        )
    }

    override fun authenticate(username: String, password: String): Boolean {
        // Mock credentials as specified in assignment task 2
        return username.equals("testuser", ignoreCase = true) && password == "Password123"
    }

    private fun UserDto.toDomainUser(): User {
        return User(
            id = id,
            name = name ?: "Customer Name",
            username = username ?: "customer",
            email = email ?: "customer@bank.com",
            phone = phone ?: "+44 20 7946 0912",
            website = website ?: "www.example.com",
            companyName = company?.name ?: "Demmo Banking"
        )
    }
}
