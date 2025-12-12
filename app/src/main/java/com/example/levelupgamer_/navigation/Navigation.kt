package com.example.levelupgamer_.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.levelupgamer_.LevelUpApplication
import com.example.levelupgamer_.ui.screen.*
import com.example.levelupgamer_.viewmodel.AdminViewModel
import com.example.levelupgamer_.viewmodel.CartViewModel
import com.example.levelupgamer_.viewmodel.CatalogoViewModel
import com.example.levelupgamer_.viewmodel.EditProductViewModel
import com.example.levelupgamer_.viewmodel.LoginViewModel
import com.example.levelupgamer_.viewmodel.SessionViewModel
import com.example.levelupgamer_.viewmodel.SplashViewModel
import com.example.levelupgamer_.viewmodel.EditProfileViewModel

object AdminViewModelFactory {
    val Factory: ViewModelProvider.Factory = viewModelFactory {
        initializer {
            val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as LevelUpApplication)
            val productoRepository = application.container.productoRepository
            AdminViewModel(productoRepository)
        }
    }
}

object EditProductViewModelFactory {
    val Factory: ViewModelProvider.Factory = viewModelFactory {
        initializer {
            val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as LevelUpApplication)
            val productoRepository = application.container.productoRepository
            EditProductViewModel(this.createSavedStateHandle(), productoRepository)
        }
    }
}

@Composable
fun Navigation() {
    val navController = rememberNavController()
    val cartViewModel: CartViewModel = viewModel()
    val sessionViewModel: SessionViewModel = viewModel(factory = SessionViewModel.Factory)
    val loginViewModel: LoginViewModel = viewModel(factory = LoginViewModel.Factory(sessionViewModel))
    val splashViewModel: SplashViewModel = viewModel(factory = SplashViewModel.Factory(sessionViewModel))
    val editProfileViewModel: EditProfileViewModel = viewModel(factory = EditProfileViewModel.Factory(sessionViewModel))
    val adminViewModel: AdminViewModel = viewModel(factory = AdminViewModelFactory.Factory)
    val catalogoViewModel: CatalogoViewModel = viewModel(factory = CatalogoViewModel.Factory)

    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") {
            SplashScreen(navController = navController, splashViewModel = splashViewModel)
        }
        composable("login") {
            LoginScreen(navController = navController, loginViewModel = loginViewModel)
        }
        composable("logout") {
            LogoutScreen(navController = navController, sessionViewModel = sessionViewModel, loginViewModel = loginViewModel)
        }
        composable("register") {
            RegisterScreen(navController = navController)
        }
        composable("catalog") {
            CatalogoScreen(
                navController = navController,
                cartViewModel = cartViewModel,
                catalogoViewModel = catalogoViewModel
            )
        }
        composable("admin") {
            AdminScreen(viewModel = adminViewModel, sessionViewModel = sessionViewModel, navController = navController)
        }
        composable("add_product") {
            AddProductScreen(viewModel = adminViewModel) { navController.popBackStack() }
        }
        composable(
            route = "edit_product/{productId}",
            arguments = listOf(navArgument("productId") { type = NavType.IntType })
        ) {
            EditProductScreen(navController = navController, viewModel = viewModel(factory = EditProductViewModelFactory.Factory))
        }
        composable("api_products") {
            ApiProductsScreen(navController = navController, cartViewModel = cartViewModel)
        }
        composable("profile") {
            ProfileScreen(navController = navController, sessionViewModel = sessionViewModel)
        }
        composable("edit_profile") {
            EditProfileScreen(navController = navController, editProfileViewModel = editProfileViewModel)
        }
        composable(
            route = "resumen/{email}",
            arguments = listOf(navArgument("email") { type = NavType.StringType })
        ) { backStackEntry ->
            ResumenScreen(navController = navController, email = backStackEntry.arguments?.getString("email"))
        }
        composable("image_picker") {
            PantallaSelectorImagen()
        }
        composable("location") {
            UbicacionScreen()
        }
        composable("cart") {
            CarritoScreen(navController = navController, cartViewModel = cartViewModel)
        }
        composable("news") {
            NewsScreen(navController = navController)
        }
    }
}
