package com.example.gg.ui.login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.gg.data.mock.MockData
import com.example.gg.domain.model.Waiter

class LoginViewModel : ViewModel() {

    private val _loginState = MutableLiveData<LoginState>()
    val loginState: LiveData<LoginState> = _loginState

    fun login(waiterId: String, password: String) {
        if (waiterId.isBlank() || password.isBlank()) {
            _loginState.value = LoginState.Error("Заполните все поля")
            return
        }
        val waiter = MockData.findWaiter(waiterId, password)
        if (waiter != null) {
            _loginState.value = LoginState.Success(waiter)
        } else {
            _loginState.value = LoginState.Error("Неверный ID или пароль")
        }
    }
}

sealed class LoginState {
    data class Success(val waiter: Waiter) : LoginState()
    data class Error(val message: String) : LoginState()
}
