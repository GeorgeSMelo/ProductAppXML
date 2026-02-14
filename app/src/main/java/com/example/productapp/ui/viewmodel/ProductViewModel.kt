package com.example.productapp.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.productapp.data.model.Product
import com.example.productapp.data.repository.ProductRepository
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {

    private val repository = ProductRepository()

    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> = _products

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    fun fetchProducts() {
        viewModelScope.launch {
            _isLoading.value = true
            val result = repository.getProducts()
            _products.value = result ?: emptyList()
            _isLoading.value = false
        }
    }
    fun saveProduct(product: Product) {
        repository.saveProduct(product) { success ->
            if (success) {
            } else {

            }
        }
    }

}
