package com.example.bankapp.domain.model

data class Transaction(
    val id: String,
    val title: String,
    val date: String,
    val amount: String,
    val isCredit: Boolean
)
