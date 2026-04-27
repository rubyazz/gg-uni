package com.example.gg.data.repository

import com.example.gg.domain.model.Order
import com.example.gg.domain.model.OrderItem
import com.example.gg.domain.model.OrderStatus
import com.example.gg.domain.repository.OrderRepository
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import java.util.concurrent.atomic.AtomicLong

class OrderRepositoryImpl : OrderRepository {

    private val mutex = Mutex()
    private val orderIdCounter = AtomicLong(1)
    private val orderItemIdCounter = AtomicLong(1)

    private val orders = mutableListOf<Order>()
    private val orderItemsMap = mutableMapOf<Long, MutableList<OrderItem>>()

    override suspend fun createOrder(tableId: Int, waiterId: String): Order = mutex.withLock {
        val id = orderIdCounter.getAndIncrement()
        val order = Order(
            id = id,
            tableId = tableId,
            waiterId = waiterId,
            status = OrderStatus.OPEN,
            items = emptyList(),
            createdAt = System.currentTimeMillis()
        )
        orders.add(order)
        orderItemsMap[id] = mutableListOf()
        order
    }

    override suspend fun getActiveOrderByTable(tableId: Int): Order? = mutex.withLock {
        val order = orders.find {
            it.tableId == tableId && it.status == OrderStatus.OPEN
        } ?: return null
        order.copy(items = orderItemsMap[order.id]?.toList() ?: emptyList())
    }

    override suspend fun addOrderItem(orderId: Long, item: OrderItem) {
        mutex.withLock {
            val items = orderItemsMap.getOrPut(orderId) { mutableListOf() }
            val existing = items.find { it.menuItemId == item.menuItemId }
            if (existing != null) {
                val index = items.indexOf(existing)
                items[index] = existing.copy(quantity = existing.quantity + item.quantity)
            } else {
                items.add(item.copy(id = orderItemIdCounter.getAndIncrement(), orderId = orderId))
            }
        }
    }

    override suspend fun removeOrderItem(orderItemId: Long) {
        mutex.withLock {
            for ((_, items) in orderItemsMap) {
                val removed = items.removeAll { it.id == orderItemId }
                if (removed) break
            }
        }
    }

    override suspend fun updateOrderItemQuantity(orderItemId: Long, quantity: Int) {
        mutex.withLock {
            for ((_, items) in orderItemsMap) {
                val index = items.indexOfFirst { it.id == orderItemId }
                if (index >= 0) {
                    if (quantity <= 0) {
                        items.removeAt(index)
                    } else {
                        items[index] = items[index].copy(quantity = quantity)
                    }
                    break
                }
            }
        }
    }

    override suspend fun closeOrder(orderId: Long): Order = mutex.withLock {
        val index = orders.indexOfFirst { it.id == orderId }
        if (index < 0) throw IllegalArgumentException("Order not found: $orderId")
        val closed = orders[index].copy(
            status = OrderStatus.CLOSED,
            closedAt = System.currentTimeMillis(),
            items = orderItemsMap[orderId]?.toList() ?: emptyList()
        )
        orders[index] = closed
        closed
    }

    override suspend fun getClosedOrdersByWaiter(waiterId: String): List<Order> = mutex.withLock {
        orders.filter {
            it.waiterId == waiterId && it.status == OrderStatus.CLOSED
        }.map { order ->
            order.copy(items = orderItemsMap[order.id]?.toList() ?: emptyList())
        }
    }

    override suspend fun getOrderItems(orderId: Long): List<OrderItem> = mutex.withLock {
        orderItemsMap[orderId]?.toList() ?: emptyList()
    }
}
