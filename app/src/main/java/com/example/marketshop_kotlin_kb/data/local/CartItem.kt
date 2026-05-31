package com.example.marketshop_kotlin_kb.data.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_items")
data class CartItem(
    @PrimaryKey @ColumnInfo(name = "product_id") val productId: Int,
    val title: String,
    val price: Double,
    val image: String,
    val quantity: Int
)
