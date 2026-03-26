package com.example.mvimvvm

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mvimvvm.databinding.ActivitySkincareAppMvvmBinding

class skincare_app_mvvm : AppCompatActivity() {
        private lateinit var binding: ActivitySkincareAppMvvmBinding
        private val viewModel: SkincareViewModelMVVM by viewModels()

        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            binding = ActivitySkincareAppMvvmBinding.inflate(layoutInflater)
            setContentView(binding.root)

            binding.btnAdd1.setOnClickListener { viewModel.addToCart("Vitamin C Serum", 12.99) }
            binding.btnAdd2.setOnClickListener { viewModel.addToCart("Moisturizer", 18.50) }
            binding.btnAdd3.setOnClickListener { viewModel.addToCart("Retinol Cream", 24.00) }
            binding.btnCheckout.setOnClickListener { viewModel.checkout() }
            binding.btnReset.setOnClickListener { viewModel.reset() }

            viewModel.cartCount.observe(this) { count ->
                val total = viewModel.total.value ?: 0.0
                binding.tvCount.text = String.format("Cart: %d · $%.2f", count, total)
            }
            viewModel.total.observe(this) { total ->
                val count = viewModel.cartCount.value ?: 0
                binding.tvCount.text = String.format("Cart: %d · $%.2f", count, total)
            }
            viewModel.message.observe(this) { binding.tvMessage.text = it }
        }
    }
