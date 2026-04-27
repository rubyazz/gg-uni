package com.example.gg.data.repository

import com.example.gg.data.mock.MockData
import com.example.gg.domain.model.MenuCategory
import com.example.gg.domain.model.MenuItem
import com.example.gg.domain.repository.MenuRepository

class MenuRepositoryImpl : MenuRepository {

    private var menuItems = MockData.menuItems

    override suspend fun getAllMenuItems(): List<MenuItem> {
        return menuItems
    }

    override suspend fun getMenuItemsByCategory(category: MenuCategory): List<MenuItem> {
        return menuItems.filter { it.category == category }
    }

    override suspend fun getMenuItemById(id: Long): MenuItem? {
        return menuItems.find { it.id == id }
    }

    override suspend fun initializeMenu(items: List<MenuItem>) {
        menuItems = items
    }
}
