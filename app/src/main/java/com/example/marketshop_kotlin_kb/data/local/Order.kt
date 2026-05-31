package com.example.marketshop_kotlin_kb.data.local
import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "orders")
data class Order(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val fullName: String,
    val phone: String,
    val address: String,
    val city: String,
    val total: Double,
    val date: Long = System.currentTimeMillis()
)
