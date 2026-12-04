package com.example.lab3.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.lab3.ui.screens.FavoritesScreen
import com.example.lab3.ui.screens.HomeScreen
import com.example.lab3.ui.screens.product.ProductRoute

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Home) {

        composable<Home> {
            HomeScreen(
                onProductClick = { productId ->
                    navController.navigate(ProductDetails(productId = productId))
                },
                onFavoritesClick = {
                    navController.navigate(Favorites)
                }
            )
        }

        composable<ProductDetails> { backStackEntry ->
            val route = backStackEntry.toRoute<ProductDetails>()

            ProductRoute(
                productId = route.productId,
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable<Favorites> {
            FavoritesScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
