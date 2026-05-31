package com.example.marketshop_kotlin_kb.ui.screens
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.marketshop_kotlin_kb.data.local.AppDatabase
import com.example.marketshop_kotlin_kb.data.local.CartItem
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
class CartViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getDatabase(application).cartDao()
    val cartItems = dao.getAllItems().stateIn(viewModelScope,
        SharingStarted.WhileSubscribed(5000), emptyList())
    fun addToCart(newItem: CartItem) {
        viewModelScope.launch {
            val existing = cartItems.value.find { it.productId == newItem.productId }
            if (existing != null) dao.insertItem(existing.copy(quantity = existing.quantity + newItem.quantity))
            else dao.insertItem(newItem)
        }
    }
    fun increaseQuantity(item: CartItem) {
        viewModelScope.launch { dao.insertItem(item.copy(quantity = item.quantity + 1)) }
    }
    fun decreaseQuantity(item: CartItem) {
        viewModelScope.launch {
            if (item.quantity > 1) dao.insertItem(item.copy(quantity = item.quantity - 1))
            else dao.deleteItem(item)
        }
    }
    fun removeItem(item: CartItem) { viewModelScope.launch { dao.deleteItem(item) } }
    fun clearCart() { viewModelScope.launch { dao.clearCart() } }
    fun total(items: List<CartItem>) = items.sumOf { it.price * it.quantity }
}
