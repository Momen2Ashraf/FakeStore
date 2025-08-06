package com.example.fakestore.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fakestore.data.Product
import com.example.fakestore.network.RetrofitInstance
import kotlinx.coroutines.launch

class ProductsViewModel : ViewModel() {
    private val _products = mutableStateOf<List<Product>>(emptyList())

    val products: State<List<Product>> = _products

    init {
        fetchProducts()
    }

    fun fetchProducts() {
        viewModelScope.launch {
            try {
                val allProducts = RetrofitInstance.api.getProducts()
                _products.value = allProducts
                println("Fetched products: $allProducts")
            } catch (e: Exception) {
                println("Error fetching products: ${e.message}")
                e.printStackTrace()
            }
        }
    }
}