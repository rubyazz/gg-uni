package com.example.gg.ui.dashboard

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.gg.RestaurantApp
import com.example.gg.domain.model.SalaryResult
import com.example.gg.domain.repository.OrderRepository
import com.example.gg.domain.usecase.CalculateSalaryUseCase
import kotlinx.coroutines.launch

class DashboardViewModel(application: Application) : AndroidViewModel(application) {

    private val orderRepository = (application as RestaurantApp).orderRepository
    private val calculateSalaryUseCase = CalculateSalaryUseCase()

    private val _salaryResult = MutableLiveData<SalaryResult>()
    val salaryResult: LiveData<SalaryResult> = _salaryResult

    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> = _isLoading

    fun loadDashboard(waiterId: String, penalty: Double) {
        _isLoading.value = true
        viewModelScope.launch {
            val closedOrders = orderRepository.getClosedOrdersByWaiter(waiterId)
            val result = calculateSalaryUseCase.execute(closedOrders, penalty)
            _salaryResult.postValue(result)
            _isLoading.postValue(false)
        }
    }
}
