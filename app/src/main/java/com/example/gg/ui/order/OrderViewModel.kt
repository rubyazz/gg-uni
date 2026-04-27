package com.example.gg.ui.order

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.gg.RestaurantApp
import com.example.gg.domain.model.MenuCategory
import com.example.gg.domain.model.MenuItem
import com.example.gg.domain.model.Order
import com.example.gg.domain.model.OrderItem
import com.example.gg.domain.repository.MenuRepository
import com.example.gg.domain.repository.OrderRepository
import kotlinx.coroutines.launch

class OrderViewModel(application: Application) : AndroidViewModel(application) {

    private val orderRepository = (application as RestaurantApp).orderRepository
    private val menuRepository = (application as RestaurantApp).menuRepository

    private val _order = MutableLiveData<Order?>()
    val order: LiveData<Order?> = _order

    private val _menuItems = MutableLiveData<List<MenuItem>>()
    val menuItems: LiveData<List<MenuItem>> = _menuItems

    private val _totalAmount = MutableLiveData(0.0)
    val totalAmount: LiveData<Double> = _totalAmount

    private val _orderItems = MutableLiveData<List<OrderItem>>()
    val orderItems: LiveData<List<OrderItem>> = _orderItems

    private val _orderClosed = MutableLiveData(false)
    val orderClosed: LiveData<Boolean> = _orderClosed

    private var currentCategory = MenuCategory.FOOD

    fun loadOrder(tableId: Int, waiterId: String) {
        viewModelScope.launch {
            var activeOrder = orderRepository.getActiveOrderByTable(tableId)
            if (activeOrder == null) {
                activeOrder = orderRepository.createOrder(tableId, waiterId)
            }
            _order.postValue(activeOrder)
            updateOrderData(activeOrder)
            loadMenuItems(currentCategory)
        }
    }

    fun loadMenuItems(category: MenuCategory) {
        currentCategory = category
        viewModelScope.launch {
            val items = menuRepository.getMenuItemsByCategory(category)
            _menuItems.postValue(items)
        }
    }

    fun addMenuItem(menuItem: MenuItem) {
        val currentOrder = _order.value ?: return
        viewModelScope.launch {
            val orderItem = OrderItem(
                orderId = currentOrder.id,
                menuItemId = menuItem.id,
                menuItemName = menuItem.name,
                quantity = 1,
                priceAtOrder = menuItem.price
            )
            orderRepository.addOrderItem(currentOrder.id, orderItem)
            refreshOrder()
        }
    }

    fun updateItemQuantity(orderItemId: Long, newQuantity: Int) {
        viewModelScope.launch {
            orderRepository.updateOrderItemQuantity(orderItemId, newQuantity)
            refreshOrder()
        }
    }

    fun removeOrderItem(orderItemId: Long) {
        viewModelScope.launch {
            orderRepository.removeOrderItem(orderItemId)
            refreshOrder()
        }
    }

    fun closeOrder() {
        val currentOrder = _order.value ?: return
        viewModelScope.launch {
            val closed = orderRepository.closeOrder(currentOrder.id)
            _orderClosed.postValue(true)
        }
    }

    private suspend fun refreshOrder() {
        val currentOrder = _order.value ?: return
        val updated = orderRepository.getActiveOrderByTable(currentOrder.tableId)
        if (updated != null) {
            _order.postValue(updated)
            updateOrderData(updated)
        }
    }

    private fun updateOrderData(order: Order) {
        _totalAmount.postValue(order.totalAmount)
        _orderItems.postValue(order.items)
    }
}
