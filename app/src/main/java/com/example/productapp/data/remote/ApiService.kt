package com.example.productapp.data.remote

import com.example.productapp.data.model.Product
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {

    @GET("products")
    suspend fun getProducts(): Response<List<Product>>
}
