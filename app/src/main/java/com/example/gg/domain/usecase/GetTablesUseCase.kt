package com.example.gg.domain.usecase

import com.example.gg.domain.model.RestaurantTable
import com.example.gg.domain.model.TableStatus
import com.example.gg.domain.repository.OrderRepository

class GetTablesUseCase(private val orderRepository: OrderRepository) {

    suspend fun execute(mockTables: List<RestaurantTable>): List<RestaurantTable> {
        return mockTables.map { table ->
            val activeOrder = orderRepository.getActiveOrderByTable(table.id)
            if (activeOrder != null) {
                table.copy(status = TableStatus.OCCUPIED, seatedAt = activeOrder.createdAt)
            } else {
                table.copy(status = TableStatus.OPEN)
            }
        }
    }
}
