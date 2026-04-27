package com.example.gg

import android.app.Application
import com.example.gg.data.repository.MenuRepositoryImpl
import com.example.gg.data.repository.OrderRepositoryImpl
import com.example.gg.domain.repository.MenuRepository
import com.example.gg.domain.repository.OrderRepository

class RestaurantApp : Application() {

    val menuRepository: MenuRepository by lazy { MenuRepositoryImpl() }
    val orderRepository: OrderRepository by lazy { OrderRepositoryImpl() }

    override fun onCreate() {
        super.onCreate()
        instance = this
    }

    companion object {
        lateinit var instance: RestaurantApp
            private set
    }
}
