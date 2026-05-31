package com.example.marketshop_kotlin_kb.data
data class Rating(val rate: Double, val count: Int)
data class ProductDto(
    val id: Int,
    val title: String,
    val price: Double,
    val description: String,
    val category: String,
    val image: String,
    val rating: Rating = Rating(0.0, 0)
)
