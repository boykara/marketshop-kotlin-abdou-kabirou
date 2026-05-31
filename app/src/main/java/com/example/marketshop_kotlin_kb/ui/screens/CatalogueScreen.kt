package com.example.marketshop_kotlin_kb.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.marketshop_kotlin_kb.data.ProductDto
@Composable
fun CatalogueScreen(viewModel: CatalogueViewModel, onProductClick: (Int) -> Unit) {
    val products by viewModel.products.collectAsState()
    val categories by viewModel.categories.collectAsState()
    val selected by viewModel.selectedCategory.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    Column(modifier = Modifier.fillMaxSize()) {
        LazyRow(contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(selected = selected == null,
                    onClick = { viewModel.loadProducts(null) },
                    label = { Text("Tous") })
            }
            items(categories) { cat ->
                FilterChip(selected = selected == cat,
                    onClick = { viewModel.loadProducts(cat) },
                    label = { Text(cat.replaceFirstChar { it.uppercase() }) })
            }
        }
        when {
            isLoading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator() }
            error != null -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(error!!, color = MaterialTheme.colorScheme.error)
                    Spacer(Modifier.height(8.dp))
                    Button(onClick = { viewModel.loadProducts(selected) }) { Text("Reessayer") }
                }
            }
            else -> LazyVerticalGrid(columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(products) { product -> ProductCard(product, onProductClick) }
            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductCard(product: ProductDto, onProductClick: (Int) -> Unit) {
    Card(onClick = { onProductClick(product.id) },
        modifier = Modifier.fillMaxWidth().height(280.dp),
        elevation = CardDefaults.cardElevation(4.dp)) {
        Column(modifier = Modifier.padding(8.dp)) {
            AsyncImage(model = product.image, contentDescription = product.title,
                modifier = Modifier.fillMaxWidth().height(150.dp))
            Spacer(Modifier.height(4.dp))
            Text(product.title, maxLines = 2, style = MaterialTheme.typography.titleSmall)
            Text(product.category, maxLines = 1, style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.secondary)
            val priceStr = String.format("%.2f", product.price)
            Text("$priceStr USD", color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.titleSmall)
        }
    }
}
