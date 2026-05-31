package com.example.marketshop_kotlin_kb.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.marketshop_kotlin_kb.data.local.AppDatabase
import com.example.marketshop_kotlin_kb.data.local.Order
import com.example.marketshop_kotlin_kb.data.local.OrderItem
import kotlinx.coroutines.launch
class OrderViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getDatabase(application)
    fun placeOrder(fullName: String, phone: String, address: String, city: String,
        cartItems: List<com.example.marketshop_kotlin_kb.data.local.CartItem>,
        total: Double, onDone: () -> Unit) {
        viewModelScope.launch {
            val orderId = db.orderDao().insertOrder(
                Order(fullName = fullName, phone = phone, address = address, city = city, total = total))
            db.orderDao().insertOrderItems(cartItems.map {
                OrderItem(orderId = orderId.toInt(), title = it.title,
                    price = it.price, image = it.image, quantity = it.quantity) })
            db.cartDao().clearCart()
            onDone()
        }
    }
}
@Composable
fun OrderScreen(cartViewModel: CartViewModel, orderViewModel: OrderViewModel, onOrderPlaced: () -> Unit) {
    val cartItems by cartViewModel.cartItems.collectAsState()
    val total = cartViewModel.total(cartItems)
    var fullName by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }
    var errors by remember { mutableStateOf(mapOf<String,String>()) }
    fun validate(): Boolean {
        val e = mutableMapOf<String,String>()
        if (fullName.isBlank()) e["fullName"] = "Champ obligatoire"
        if (phone.isBlank()) e["phone"] = "Champ obligatoire"
        else if (!phone.all { it.isDigit() }) e["phone"] = "Telephone invalide"
        if (address.isBlank()) e["address"] = "Champ obligatoire"
        if (city.isBlank()) e["city"] = "Champ obligatoire"
        errors = e; return e.isEmpty()
    }
    Column(modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())) {
        Text("Informations de livraison", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(value = fullName, onValueChange = { fullName = it },
            label = { Text("Nom complet") }, modifier = Modifier.fillMaxWidth(),
            isError = errors.containsKey("fullName"),
            supportingText = { errors["fullName"]?.let { Text(it) } })
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = phone, onValueChange = { phone = it },
            label = { Text("Telephone") }, modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            isError = errors.containsKey("phone"),
            supportingText = { errors["phone"]?.let { Text(it) } })
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = address, onValueChange = { address = it },
            label = { Text("Adresse") }, modifier = Modifier.fillMaxWidth(),
            isError = errors.containsKey("address"),
            supportingText = { errors["address"]?.let { Text(it) } })
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = city, onValueChange = { city = it },
            label = { Text("Ville") }, modifier = Modifier.fillMaxWidth(),
            isError = errors.containsKey("city"),
            supportingText = { errors["city"]?.let { Text(it) } })
        Spacer(Modifier.height(16.dp))
        Text("Recapitulatif", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        cartItems.forEach { item ->
            val sub = String.format("%.2f", item.price * item.quantity)
            Text(" x -- $sub USD",
                style = MaterialTheme.typography.bodySmall)
        }
        Spacer(Modifier.height(8.dp))
        val totalStr = String.format("%.2f", total)
        Text("Total : $totalStr USD", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(16.dp))
        Button(onClick = {
            if (validate()) orderViewModel.placeOrder(fullName, phone, address, city, cartItems, total) { onOrderPlaced() }
        }, modifier = Modifier.fillMaxWidth()) { Text("Confirmer la commande") }
    }
}
