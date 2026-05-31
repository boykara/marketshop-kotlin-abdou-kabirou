package com.example.marketshop_kotlin_kb
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.datastore.preferences.core.edit
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.marketshop_kotlin_kb.data.local.PrefKeys
import com.example.marketshop_kotlin_kb.data.local.darkModeFlow
import com.example.marketshop_kotlin_kb.data.local.dataStore
import com.example.marketshop_kotlin_kb.navigation.AppNavigation
import com.example.marketshop_kotlin_kb.ui.screens.*
import com.example.marketshop_kotlin_kb.ui.theme.MarketshopkotlinkbTheme
import kotlinx.coroutines.launch
class MainActivity : ComponentActivity() {
    private val catalogueViewModel: CatalogueViewModel by viewModels()
    private val cartViewModel: CartViewModel by viewModels()
    private val orderViewModel: OrderViewModel by viewModels()
    private val historyViewModel: HistoryViewModel by viewModels()
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val darkModeFlow = remember { applicationContext.darkModeFlow() }
            val isDarkMode by darkModeFlow.collectAsState(initial = false)
            val scope = rememberCoroutineScope()
            MarketshopkotlinkbTheme(darkTheme = isDarkMode) {
                val navController = rememberNavController()
                val cartItems by cartViewModel.cartItems.collectAsState()
                val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route
                Scaffold(
                    topBar = { CenterAlignedTopAppBar(title = { Text("MarketShop KB") }) },
                    bottomBar = {
                        NavigationBar {
                            NavigationBarItem(selected = currentRoute == "catalogue",
                                onClick = { navController.navigate("catalogue") { launchSingleTop = true } },
                                icon = { Icon(Icons.Default.Home, null) },
                                label = { Text("Catalogue") })
                            NavigationBarItem(selected = currentRoute == "cart",
                                onClick = { navController.navigate("cart") { launchSingleTop = true } },
                                icon = { BadgedBox(badge = {
                                    if (cartItems.isNotEmpty()) Badge { Text(cartItems.size.toString()) }
                                }) { Icon(Icons.Default.ShoppingCart, null) } },
                                label = { Text("Panier") })
                            NavigationBarItem(selected = currentRoute == "history",
                                onClick = { navController.navigate("history") { launchSingleTop = true } },
                                icon = { Icon(Icons.Default.List, null) },
                                label = { Text("Historique") })
                            NavigationBarItem(selected = currentRoute == "profile",
                                onClick = { navController.navigate("profile") { launchSingleTop = true } },
                                icon = { Icon(Icons.Default.Person, null) },
                                label = { Text("Profil") })
                        }
                    }
                ) { padding ->
                    Surface(modifier = Modifier.padding(padding)) {
                        AppNavigation(
                            navController = navController,
                            viewModel = catalogueViewModel,
                            cartViewModel = cartViewModel,
                            orderViewModel = orderViewModel,
                            historyViewModel = historyViewModel,
                            isDarkMode = isDarkMode,
                            onDarkModeToggle = { dark ->
                                scope.launch {
                                    applicationContext.dataStore.edit { it[PrefKeys.DARK_MODE] = dark }
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}
