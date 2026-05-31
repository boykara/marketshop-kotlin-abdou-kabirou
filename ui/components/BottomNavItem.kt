package com.kabirou.marketshop.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(val route: String, val icon: ImageVector, val label: String) {
    object Catalogue : BottomNavItem("catalogue", Icons.Default.List, "Catalogue")
    object Cart : BottomNavItem("cart", Icons.Default.ShoppingCart, "Panier")
    object History : BottomNavItem("history", Icons.Default.DateRange, "Historique")
    object Profile : BottomNavItem("profile", Icons.Default.Person, "Profil")
}
