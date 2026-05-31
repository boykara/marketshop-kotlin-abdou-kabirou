package com.example.marketshop_kotlin_kb.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
@Composable
fun CartScreen(viewModel: CartViewModel, onCheckout: () -> Unit) {
    val items by viewModel.cartItems.collectAsState()
    val total = viewModel.total(items)
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        if (items.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Votre panier est vide", style = MaterialTheme.typography.titleMedium) }
        } else {
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(items) { item ->
                    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        elevation = CardDefaults.cardElevation(2.dp)) {
                        Row(modifier = Modifier.padding(8.dp),
                            verticalAlignment = Alignment.CenterVertically) {
                            AsyncImage(model = item.image, contentDescription = item.title,
                                modifier = Modifier.size(64.dp))
                            Spacer(Modifier.width(8.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(item.title, maxLines = 2, style = MaterialTheme.typography.bodyMedium)
                                val subtotal = String.format("%.2f", item.price * item.quantity)
                                Text(" USD x  = $subtotal USD",
                                    color = MaterialTheme.colorScheme.primary)
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    IconButton(onClick = { viewModel.decreaseQuantity(item) },
                                        modifier = Modifier.size(28.dp)) {
                                        Icon(Icons.Default.Remove, null, modifier = Modifier.size(16.dp)) }
                                    Text(item.quantity.toString(), modifier = Modifier.padding(horizontal = 8.dp))
                                    IconButton(onClick = { viewModel.increaseQuantity(item) },
                                        modifier = Modifier.size(28.dp)) {
                                        Icon(Icons.Default.Add, null, modifier = Modifier.size(16.dp)) }
                                }
                            }
                            IconButton(onClick = { viewModel.removeItem(item) }) {
                                Icon(Icons.Default.Delete, null) }
                        }
                    }
                }
            }
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            val totalStr = String.format("%.2f", total)
            Text("Total : $totalStr USD", style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.align(Alignment.End))
            Spacer(Modifier.height(8.dp))
            Button(onClick = onCheckout, modifier = Modifier.fillMaxWidth()) {
                Text("Passer commande") }
        }
    }
}
