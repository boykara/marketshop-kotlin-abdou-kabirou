package com.example.marketshop_kotlin_kb

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.room.Room
import coil.compose.AsyncImage
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Initialisation de la base de données
        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java, "market-db"
        ).build()
        val productDao = db.productDao()

        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    val products by productDao.getAllProducts().collectAsState(initial = emptyList())
                    val scope = rememberCoroutineScope()

                    MarketScreen(
                        products = products,
                        onAddProduct = {
                            scope.launch {
                                productDao.insertProduct(
                                    ProductEntity(
                                        name = "Nouveau Produit",
                                        price = "5000 F",
                                        imageUrl = "https://via.placeholder.com/150"
                                    )
                                )
                            }
                        }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MarketScreen(products: List<ProductEntity>, onAddProduct: () -> Unit) {
    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("MarketShop KB (Room DB)") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddProduct) {
                Text("+")
            }
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).fillMaxSize().padding(horizontal = 16.dp)) {
            items(products) { product ->
                ProductItem(product)
            }
        }
    }
}

@Composable
fun ProductItem(product: ProductEntity) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp)) {
            AsyncImage(model = product.imageUrl, contentDescription = null, modifier = Modifier.size(80.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = product.name, style = MaterialTheme.typography.titleMedium)
                Text(text = product.price, color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}
