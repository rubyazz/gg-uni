package com.example.gg.domain.model

data class InventoryItem(
    val id: Long,
    val name: String,
    val category: String,
    val quantity: Int,
    val unit: String
)
