package com.example.gg.domain.usecase

import com.example.gg.domain.model.Order
import com.example.gg.domain.model.SalaryResult

class CalculateSalaryUseCase {

    companion object {
        private const val BASE_COMMISSION_RATE = 0.05
        private const val BONUS_THRESHOLD = 50_000.0
        private const val BONUS_FLAT_AMOUNT = 10_000.0
    }

    fun execute(closedOrders: List<Order>, penalties: Double): SalaryResult {
        var baseCommission = 0.0
        var bonusTotal = 0.0
        var bonusOrdersCount = 0

        for (order in closedOrders) {
            val orderTotal = order.totalAmount
            baseCommission += orderTotal * BASE_COMMISSION_RATE

            if (orderTotal >= BONUS_THRESHOLD) {
                bonusTotal += BONUS_FLAT_AMOUNT
                bonusOrdersCount++
            }
        }

        val totalEarnings = baseCommission + bonusTotal - penalties

        return SalaryResult(
            totalEarnings = if (totalEarnings > 0) totalEarnings else 0.0,
            baseCommission = baseCommission,
            bonusTotal = bonusTotal,
            penalties = penalties,
            ordersProcessed = closedOrders.size,
            bonusOrdersCount = bonusOrdersCount,
            closedOrders = closedOrders
        )
    }
}
