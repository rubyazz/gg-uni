package com.example.gg.domain.repository

import com.example.gg.domain.model.MenuCategory
import com.example.gg.domain.model.MenuItem

interface MenuRepository {
    suspend fun getAllMenuItems(): List<MenuItem>
    suspend fun getMenuItemsByCategory(category: MenuCategory): List<MenuItem>
    suspend fun getMenuItemById(id: Long): MenuItem?
    suspend fun initializeMenu(items: List<MenuItem>)
}
