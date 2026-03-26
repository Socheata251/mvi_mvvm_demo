package com.example.mvimvvm

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mvimvvm.databinding.ActivitySkincareAppMviBinding
import kotlinx.coroutines.launch

class skincare_app_mvi : AppCompatActivity() {
    private lateinit var binding: ActivitySkincareAppMviBinding
    private val viewModel: SkincareViewModelMVI by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySkincareAppMviBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnAdd1.setOnClickListener {
            viewModel.handleIntent(SkincareIntent.AddToCart("Vitamin C Serum", 12.99))
        }
        binding.btnAdd2.setOnClickListener {
            viewModel.handleIntent(SkincareIntent.AddToCart("Moisturizer", 18.50))
        }
        binding.btnAdd3.setOnClickListener {
            viewModel.handleIntent(SkincareIntent.AddToCart("Retinol Cream", 24.00))
        }
        binding.btnCheckout.setOnClickListener {
            viewModel.handleIntent(SkincareIntent.Checkout)
        }
        binding.btnReset.setOnClickListener {
            viewModel.handleIntent(SkincareIntent.Reset)
        }

        lifecycleScope.launch {
            viewModel.state.collect { state ->
                binding.tvCount.text   = String.format("Cart: %d · $%.2f", state.cartCount, state.total)
                binding.tvMessage.text = state.message
            }
        }
    }
}
