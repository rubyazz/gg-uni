package com.example.gg.domain.model

enum class MenuCategory {
    FOOD, DRINKS, DESSERTS
}

data class MenuItem(
    val id: Long,
    val name: String,
    val category: MenuCategory,
    val price: Double,
    val description: String
)
