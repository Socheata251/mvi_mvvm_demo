package com.example.mvimvvm

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class SkincareViewModelMVI : ViewModel() {

    private val _state = MutableStateFlow(SkincareState())
    val state: StateFlow<SkincareState> = _state

    fun handleIntent(intent: SkincareIntent) {
        _state.update { current ->
            when (intent) {
                is SkincareIntent.AddToCart -> current.copy(
                    cartCount = current.cartCount + 1,
                    total     = current.total + intent.price,
                    message   = "${intent.name} added"
                )
                SkincareIntent.Checkout -> current.copy(
                    message = "✓ Order placed! ${current.cartCount} items · ${"%.2f".format(current.total)}"
                )
                SkincareIntent.Reset -> SkincareState()
            }
        }
    }
}