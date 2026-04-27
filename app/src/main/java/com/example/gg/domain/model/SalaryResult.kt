package com.example.gg.domain.model

data class SalaryResult(
    val totalEarnings: Double,
    val baseCommission: Double,
    val bonusTotal: Double,
    val penalties: Double,
    val ordersProcessed: Int,
    val bonusOrdersCount: Int,
    val closedOrders: List<Order>
)
