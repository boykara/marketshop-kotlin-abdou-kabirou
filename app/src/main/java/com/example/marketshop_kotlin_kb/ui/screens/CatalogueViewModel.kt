package com.example.marketshop_kotlin_kb.ui.screens
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.marketshop_kotlin_kb.data.ApiService
import com.example.marketshop_kotlin_kb.data.ProductDto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
class CatalogueViewModel(application: Application) : AndroidViewModel(application) {
    private val _products = MutableStateFlow<List<ProductDto>>(emptyList())
    val products: StateFlow<List<ProductDto>> = _products
    private val _categories = MutableStateFlow<List<String>>(emptyList())
    val categories: StateFlow<List<String>> = _categories
    private val _selectedCategory = MutableStateFlow<String?>( null)
    val selectedCategory: StateFlow<String?> = _selectedCategory
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error
    private val api: ApiService by lazy {
        Retrofit.Builder().baseUrl("https://fakestoreapi.com/")
            .addConverterFactory(GsonConverterFactory.create()).build()
            .create(ApiService::class.java)
    }
    init { loadCategories(); loadProducts() }
    fun loadProducts(category: String? = null) {
        viewModelScope.launch {
            _isLoading.value = true; _error.value = null
            try {
                _products.value = if (category == null) api.getProducts()
                else api.getProductsByCategory(category)
                _selectedCategory.value = category
            } catch (e: Exception) { _error.value = "Erreur de connexion. Veuillez r?essayer." }
            finally { _isLoading.value = false }
        }
    }
    private fun loadCategories() {
        viewModelScope.launch {
            try { _categories.value = api.getCategories() } catch (e: Exception) {}
        }
    }
}
