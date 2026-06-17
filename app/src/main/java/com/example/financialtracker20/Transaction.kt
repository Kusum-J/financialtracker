package com.example.financialtracker20

data class Transaction(
    val id: String,
    val name: String,
    val amount: Double,
    val date: String,
    val category: String // Add category field
)
