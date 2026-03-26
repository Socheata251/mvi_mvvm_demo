package com.example.mvimvvm

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class SkincareViewModelMVVM : ViewModel() {

    private val _cartCount = MutableLiveData(0)
    val cartCount: LiveData<Int> = _cartCount

    private val _total = MutableLiveData(0.0)
    val total: LiveData<Double> = _total

    private val _message = MutableLiveData("")
    val message: LiveData<String> = _message

    fun addToCart(name: String, price: Double) {
        _cartCount.value = (_cartCount.value ?: 0) + 1
        _total.value     = (_total.value ?: 0.0) + price
        _message.value   = "$name added"
    }

    fun checkout() {
        _message.value = "✓ Order placed! ${_cartCount.value} items · ${"%.2f".format(_total.value)}"
    }

    fun reset() {
        _cartCount.value = 0
        _total.value     = 0.0
        _message.value   = ""
    }
}