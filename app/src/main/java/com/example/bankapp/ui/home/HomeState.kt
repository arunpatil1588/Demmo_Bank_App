package com.example.bankapp.ui.home

import com.example.bankapp.domain.model.Account
import com.example.bankapp.domain.model.User

data class HomeState(
    val isLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    val user: User? = null,
    val accounts: List<Account> = emptyList(),
    val errorMessage: String? = null,
    val selectedAccount: Account? = null
)
