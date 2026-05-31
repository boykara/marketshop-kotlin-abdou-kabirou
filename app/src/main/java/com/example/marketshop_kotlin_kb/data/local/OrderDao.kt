package com.example.marketshop_kotlin_kb.data.local
import androidx.room.*
import kotlinx.coroutines.flow.Flow
@Dao
interface OrderDao {
    @Insert
    suspend fun insertOrder(order: Order): Long
    @Insert
    suspend fun insertOrderItems(items: List<OrderItem>)
    @Query("SELECT * FROM orders ORDER BY date DESC")
    fun getAllOrders(): Flow<List<Order>>
    @Query("SELECT * FROM order_items WHERE order_id = :orderId")
    suspend fun getItemsForOrder(orderId: Int): List<OrderItem>
}
