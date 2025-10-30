package com.example.levelupgamer_.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.levelupgamer_.ui.screen.*
import com.example.levelupgamer_.viewmodel.SessionViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val sessionViewModel: SessionViewModel = viewModel()

    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") {
            SplashScreen(navController = navController)
        }
        composable("login") {
            LoginScreen(navController = navController, sessionViewModel = sessionViewModel)
        }
        composable("register") {
            RegisterScreen(navController = navController)
        }
        composable("catalog") {
            CatalogoScreen(navController = navController)
        }
        composable("profile") {
            ProfileScreen(navController = navController, sessionViewModel = sessionViewModel)
        }
        composable(
            route = "resumen/{email}", 
            arguments = listOf(navArgument("email") { type = NavType.StringType })
        ) {
            backStackEntry ->
            ResumenScreen(navController = navController, email = backStackEntry.arguments?.getString("email"))
        }
        composable("image_picker") {
            PantallaSelectorImagen()
        }
        composable("location") {
            UbicacionScreen()
        }
        composable("cart") {
            CarritoScreen()
        }
    }
}
