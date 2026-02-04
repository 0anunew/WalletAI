package com.example.walletai.Domain

import java.io.Serializable

data class ExpenseDomain(
    val title: String,
    val price: Double,
    val pic: String,
    val time: String
) : Serializable