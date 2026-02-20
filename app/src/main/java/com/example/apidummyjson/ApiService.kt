package com.example.apidummyjson

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @GET("products")
    suspend fun getProducts(): ProductsResponse


    @GET("products/{id}")
    suspend fun getProductById(@Path("id") id: Int): Product
}
