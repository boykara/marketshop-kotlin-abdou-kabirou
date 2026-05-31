package com.example.marketshop_kotlin_kb.ui.screens
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.marketshop_kotlin_kb.data.local.CartItem
import kotlinx.coroutines.launch
@Composable
fun DetailScreen(productId: Int, viewModel: CatalogueViewModel, cartViewModel: CartViewModel) {
    val products by viewModel.products.collectAsState()
    val product = products.find { it.id == productId }
    var quantity by remember { mutableStateOf(1) }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    Scaffold(snackbarHost = { SnackbarHost(snackbarHostState) }) { padding ->
        product?.let { item ->
            Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)
                .verticalScroll(rememberScrollState())) {
                AsyncImage(model = item.image, contentDescription = item.title,
                    modifier = Modifier.fillMaxWidth().height(300.dp))
                Spacer(Modifier.height(16.dp))
                Text(item.title, style = MaterialTheme.typography.headlineMedium)
                Text(item.category, style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.secondary)
                Spacer(Modifier.height(4.dp))
                Text("Note : /5 ( avis)",
                    style = MaterialTheme.typography.labelSmall)
                Spacer(Modifier.height(8.dp))
                Text(" $", style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.height(16.dp))
                Text(item.description, style = MaterialTheme.typography.bodyMedium)
                Spacer(Modifier.height(24.dp))
                Row(verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth()) {
                    IconButton(onClick = { if (quantity > 1) quantity-- }) {
                        Icon(Icons.Default.Remove, contentDescription = "Moins") }
                    Text(quantity.toString(), style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.padding(horizontal = 16.dp))
                    IconButton(onClick = { quantity++ }) {
                        Icon(Icons.Default.Add, contentDescription = "Plus") }
                }
                Spacer(Modifier.height(16.dp))
                Button(onClick = {
                    cartViewModel.addToCart(CartItem(
                        productId = item.id, title = item.title,
                        price = item.price, image = item.image, quantity = quantity))
                    scope.launch { snackbarHostState.showSnackbar("Ajout? au panier !") }
                }, modifier = Modifier.fillMaxWidth()) {
                    Text("Ajouter au panier ( $)")
                }
            }
        }
    }
}
