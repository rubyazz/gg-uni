package com.example.gg.domain.repository

import com.example.gg.domain.model.Order
import com.example.gg.domain.model.OrderItem

interface OrderRepository {
    suspend fun createOrder(tableId: Int, waiterId: String): Order
    suspend fun getActiveOrderByTable(tableId: Int): Order?
    suspend fun addOrderItem(orderId: Long, item: OrderItem)
    suspend fun removeOrderItem(orderItemId: Long)
    suspend fun updateOrderItemQuantity(orderItemId: Long, quantity: Int)
    suspend fun closeOrder(orderId: Long): Order
    suspend fun getClosedOrdersByWaiter(waiterId: String): List<Order>
    suspend fun getOrderItems(orderId: Long): List<OrderItem>
}
