package com.example.sneakify.Navigation


import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.sneakify.screen.ProductDetailsScreen
import com.example.sneakify.screen.ProductScreen
import com.example.sneakify.screen.ShoppingScreen
import com.example.sneakify.screen.SignInSignUpScreen
import com.example.sneakify.screen.SplashScreen
import kotlinx.coroutines.delay

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    startDestination: String = NavigationItem.SPLASH
) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = startDestination) {

        composable(NavigationItem.SPLASH) {
            SplashScreen(navController)
            LaunchedEffect(true) {
                delay(2000)
                navController.navigate(NavigationItem.SIGN_IN_SIGN_UP)
            }
        }
        composable(NavigationItem.SIGN_IN_SIGN_UP) {
            SignInSignUpScreen(navController)
        }
        composable(NavigationItem.PRODUCT) {
            ProductScreen(navController)
        }
        composable(
            "${NavigationItem.PRODUCT_DETAILS}/{id}",
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) { backStackEntry: NavBackStackEntry ->
            val id = backStackEntry.arguments?.getString("id")
            if (id != null) {
                ProductDetailsScreen(id, navController)
            }
        }
        composable(NavigationItem.SHOPPING_CART) {
            ShoppingScreen(navController)
        }
    }
}
