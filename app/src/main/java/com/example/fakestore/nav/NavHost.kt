package com.example.fakestore.nav

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.fakestore.data.Product
import com.example.fakestore.screens.DetailScreen
import com.example.fakestore.screens.MainScreen
import com.example.fakestore.viewmodel.ProductsViewModel
import com.google.gson.Gson
import java.net.URLDecoder
import java.nio.charset.StandardCharsets

@Composable
fun NavigationHost(modifier: Modifier,viewModel: ProductsViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "screen1"
    ) {
        composable("screen1") {
            MainScreen(navController = navController).ProductsList(modifier,viewModel)
        }
        composable(
            "screen2/{product}",
            arguments = listOf(navArgument("product",){
                type = NavType.StringType
            })
        ) { backStackEntry ->
            val productJson = backStackEntry.arguments?.getString("product")
            val decodedJson = URLDecoder.decode(productJson, StandardCharsets.UTF_8.toString())
            val product = Gson().fromJson(decodedJson, Product::class.java)
            DetailScreen(navController = navController).DetailView(modifier,product)
        }
    }
}