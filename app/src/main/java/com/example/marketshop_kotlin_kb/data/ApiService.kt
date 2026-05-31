package com.example.marketshop_kotlin_kb.data
import retrofit2.http.GET
import retrofit2.http.Path
interface ApiService {
    @GET("products")
    suspend fun getProducts(): List<ProductDto>
    @GET("products/{id}")
    suspend fun getProductById(@Path("id") id: Int): ProductDto
    @GET("products/categories")
    suspend fun getCategories(): List<String>
    @GET("products/category/{name}")
    suspend fun getProductsByCategory(@Path("name") name: String): List<ProductDto>
}
