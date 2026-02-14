package com.example.productapp.data.repository

import com.example.productapp.data.model.Product
import com.example.productapp.data.remote.RetrofitInstance
import com.google.firebase.firestore.FirebaseFirestore

class ProductRepository {

    private val db = FirebaseFirestore.getInstance()

    suspend fun getProducts(): List<Product>? {
        val response = RetrofitInstance.api.getProducts()
        return if (response.isSuccessful) {
            response.body()
        } else {
            null
        }
    }

    fun saveProduct(product: Product, onResult: (Boolean) -> Unit) {
        db.collection("products")
            .add(product)
            .addOnSuccessListener {
                onResult(true)
            }
            .addOnFailureListener {
                onResult(false)
            }
    }
}
