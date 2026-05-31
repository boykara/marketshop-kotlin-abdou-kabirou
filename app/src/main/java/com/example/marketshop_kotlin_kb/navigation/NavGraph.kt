package com.example.marketshop_kotlin_kb.navigation
import androidx.compose.runtime.*
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.marketshop_kotlin_kb.ui.screens.*
@Composable
fun AppNavigation(navController: NavHostController, viewModel: CatalogueViewModel,
    cartViewModel: CartViewModel, orderViewModel: OrderViewModel,
    historyViewModel: HistoryViewModel, isDarkMode: Boolean, onDarkModeToggle: (Boolean) -> Unit) {
    NavHost(navController = navController, startDestination = "catalogue") {
        composable("catalogue") {
            CatalogueScreen(viewModel = viewModel,
                onProductClick = { id -> navController.navigate("detail/$id") })
        }
        composable("detail/{productId}",
            arguments = listOf(navArgument("productId") { type = NavType.IntType })
        ) { back ->
            val id = back.arguments?.getInt("productId") ?: 0
            DetailScreen(productId = id, viewModel = viewModel, cartViewModel = cartViewModel)
        }
        composable("cart") {
            CartScreen(viewModel = cartViewModel, onCheckout = { navController.navigate("order") })
        }
        composable("order") {
            OrderScreen(cartViewModel = cartViewModel, orderViewModel = orderViewModel,
                onOrderPlaced = { navController.navigate("history") { popUpTo("catalogue") } })
        }
        composable("history") { HistoryScreen(viewModel = historyViewModel) }
        composable("profile") { ProfileScreen(isDarkMode = isDarkMode, onDarkModeToggle = onDarkModeToggle) }
    }
}
