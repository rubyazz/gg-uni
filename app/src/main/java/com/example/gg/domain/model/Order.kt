package com.example.gg.domain.model

enum class OrderStatus {
    OPEN, CLOSED
}

data class Order(
    val id: Long = 0,
    val tableId: Int,
    val waiterId: String,
    val status: OrderStatus,
    val items: List<OrderItem> = emptyList(),
    val createdAt: Long,
    val closedAt: Long? = null
) {
    val totalAmount: Double
        get() = items.sumOf { it.priceAtOrder * it.quantity }
}

data class OrderItem(
    val id: Long = 0,
    val orderId: Long = 0,
    val menuItemId: Long,
    val menuItemName: String,
    val quantity: Int,
    val priceAtOrder: Double
)
