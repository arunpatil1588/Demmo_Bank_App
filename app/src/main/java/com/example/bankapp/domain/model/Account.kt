package com.example.bankapp.domain.model

data class Account(
    val id: String,
    val type: AccountType,
    val maskedNumber: String,
    val balance: String,
    val rawBalance: Double,
    val transactions: List<Transaction> = emptyList()
)
