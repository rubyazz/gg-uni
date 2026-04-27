package com.example.gg.ui.tables

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.gg.RestaurantApp
import com.example.gg.data.mock.MockData
import com.example.gg.domain.model.RestaurantTable
import com.example.gg.domain.usecase.GetTablesUseCase
import kotlinx.coroutines.launch

class TablesViewModel(application: Application) : AndroidViewModel(application) {

    private val orderRepository = (application as RestaurantApp).orderRepository
    private val getTablesUseCase = GetTablesUseCase(orderRepository)

    private val _tables = MutableLiveData<List<RestaurantTable>>()
    val tables: LiveData<List<RestaurantTable>> = _tables

    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> = _isLoading

    fun loadTables() {
        _isLoading.value = true
        viewModelScope.launch {
            val tables = getTablesUseCase.execute(MockData.tables)
            _tables.postValue(tables)
            _isLoading.postValue(false)
        }
    }

    fun refreshTables() {
        loadTables()
    }
}
