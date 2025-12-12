package com.example.levelupgamer_.ui.screen

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import com.example.levelupgamer_.viewmodel.LoginViewModel
import com.example.levelupgamer_.viewmodel.SessionViewModel

@Composable
fun LogoutScreen(
    navController: NavController,
    sessionViewModel: SessionViewModel,
    loginViewModel: LoginViewModel
) {
    LaunchedEffect(Unit) {
        sessionViewModel.logout()
        loginViewModel.resetState()
        navController.navigate("login") {
            popUpTo(navController.graph.findStartDestination().id) {
                inclusive = true
            }
            launchSingleTop = true
        }
    }
}
