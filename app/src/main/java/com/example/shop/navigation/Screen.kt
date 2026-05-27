package com.example.shop.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector? = null) {
    object Catalogue : Screen("catalogue", "Catalogue", Icons.Default.Home)
    object ProductDetail : Screen("detail/{productId}", "Détail") {
        fun createRoute(productId: Int) = "detail/$productId"
    }
    object Cart : Screen("cart", "Panier", Icons.Default.ShoppingCart)
    object Checkout : Screen("checkout", "Commande")
    object History : Screen("history", "Historique", Icons.Default.List)
    object Profile : Screen("profile", "Profil", Icons.Default.Person)
}

val bottomNavItems = listOf(
    Screen.Catalogue,
    Screen.Cart,
    Screen.History,
    Screen.Profile
)
