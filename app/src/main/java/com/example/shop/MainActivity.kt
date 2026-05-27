package com.example.shop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.shop.navigation.Screen
import com.example.shop.navigation.bottomNavItems
import com.example.shop.ui.MainViewModel
import com.example.shop.ui.screens.cart.CartScreen
import com.example.shop.ui.screens.catalogue.CatalogueScreen
import com.example.shop.ui.screens.checkout.CheckoutScreen
import com.example.shop.ui.screens.detail.ProductDetailScreen
import com.example.shop.ui.screens.history.HistoryScreen
import com.example.shop.ui.screens.profile.ProfileScreen
import com.example.shop.ui.theme.ShopTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val mainViewModel: MainViewModel = viewModel()
            val isDarkMode by mainViewModel.isDarkMode.collectAsState()

            ShopTheme(darkTheme = isDarkMode) {
                MainScreen(mainViewModel)
            }
        }
    }
}

@Composable
fun MainScreen(mainViewModel: MainViewModel) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    Scaffold(
        bottomBar = {
            if (bottomNavItems.any { it.route == currentDestination?.route }) {
                NavigationBar {
                    bottomNavItems.forEach { screen ->
                        NavigationBarItem(
                            icon = { Icon(screen.icon!!, contentDescription = screen.title) },
                            label = { Text(screen.title) },
                            selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Catalogue.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Catalogue.route) {
                CatalogueScreen(
                    repository = mainViewModel.repository,
                    onProductClick = { productId ->
                        navController.navigate(Screen.ProductDetail.createRoute(productId))
                    }
                )
            }
            composable(
                route = Screen.ProductDetail.route,
                arguments = listOf(navArgument("productId") { type = NavType.IntType })
            ) { backStackEntry ->
                val productId = backStackEntry.arguments?.getInt("productId") ?: 0
                ProductDetailScreen(
                    productId = productId,
                    repository = mainViewModel.repository,
                    onBack = { navController.popBackStack() }
                )
            }
            composable(Screen.Cart.route) {
                CartScreen(
                    repository = mainViewModel.repository,
                    onCheckout = { navController.navigate(Screen.Checkout.route) }
                )
            }
            composable(Screen.Checkout.route) {
                CheckoutScreen(
                    repository = mainViewModel.repository,
                    onOrderPlaced = {
                        navController.navigate(Screen.History.route) {
                            popUpTo(Screen.Catalogue.route)
                        }
                    },
                    onBack = { navController.popBackStack() }
                )
            }
            composable(Screen.History.route) {
                HistoryScreen(repository = mainViewModel.repository)
            }
            composable(Screen.Profile.route) {
                ProfileScreen(
                    mainViewModel = mainViewModel,
                    profileRepository = mainViewModel.profileRepository,
                    repository = mainViewModel.repository
                )
            }
        }
    }
}
