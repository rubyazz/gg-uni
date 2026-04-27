package com.example.gg.domain.model

enum class TableStatus {
    OPEN, OCCUPIED, CALLING_BILL
}

data class RestaurantTable(
    val id: Int,
    val name: String,
    val capacity: Int,
    val status: TableStatus,
    val seatedAt: Long? = null
)
