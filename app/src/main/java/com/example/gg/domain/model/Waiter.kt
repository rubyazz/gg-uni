package com.example.gg.domain.model

data class Waiter(
    val id: String,
    val name: String,
    val password: String,
    val penalty: Double = 0.0
)
