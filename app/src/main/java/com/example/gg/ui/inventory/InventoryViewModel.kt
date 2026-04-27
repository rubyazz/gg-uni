package com.example.gg.ui.inventory

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.gg.data.mock.MockData
import com.example.gg.domain.model.InventoryItem

class InventoryViewModel : ViewModel() {

    private val _inventory = MutableLiveData<List<InventoryItem>>()
    val inventory: LiveData<List<InventoryItem>> = _inventory

    fun loadInventory() {
        _inventory.value = MockData.inventory
    }
}
