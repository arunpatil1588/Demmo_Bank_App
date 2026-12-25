package com.example.bankapp.domain.repository

import com.example.bankapp.domain.model.Account
import com.example.bankapp.domain.model.User
import com.example.bankapp.domain.util.Resource

interface UserRepository {
    suspend fun fetchCustomerInfo(): Resource<User>
    fun getMockBankingAccounts(): List<Account>
    fun authenticate(username: String, password: String): Boolean
}
