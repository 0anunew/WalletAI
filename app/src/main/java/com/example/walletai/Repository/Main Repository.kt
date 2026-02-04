package com.example.walletai.Repository

import com.example.walletai.Domain.ExpenseDomain

class MainRepository {
    val items = listOf(
        ExpenseDomain("Resturant", 573.12, "resturant", "17 jun 2025 19:15"),
        ExpenseDomain("McDonald", 77.82, "mcdonald", "16 jun 2025 13:57"),
        ExpenseDomain("Cinema", 23.0, "cinema", "15 jun 2025 22:00"),
    )
}