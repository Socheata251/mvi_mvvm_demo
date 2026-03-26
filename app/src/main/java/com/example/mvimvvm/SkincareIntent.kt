package com.example.mvimvvm

sealed class SkincareIntent {
    data class AddToCart(val name: String, val price: Double) : SkincareIntent()
    object Checkout : SkincareIntent()
    object Reset    : SkincareIntent()
}