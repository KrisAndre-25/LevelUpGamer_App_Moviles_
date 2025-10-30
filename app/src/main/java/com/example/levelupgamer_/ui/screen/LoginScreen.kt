package com.example.levelupgamer_.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.levelupgamer_.ui.components.CampoDeTextoEstilizado
import com.example.levelupgamer_.viewmodel.LoginViewModel
import com.example.levelupgamer_.viewmodel.SessionViewModel

@Composable
fun LoginScreen(
    navController: NavController, 
    loginViewModel: LoginViewModel = viewModel(factory = LoginViewModel.Factory),
    sessionViewModel: SessionViewModel // Recibimos el SessionViewModel
) {
    val uiState by loginViewModel.uiState.collectAsState()

    LaunchedEffect(uiState.loginExitoso) {
        if (uiState.loginExitoso) {
            navController.navigate("catalog") {
                popUpTo("login") { inclusive = true }
            }
        }
    }

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Iniciar Sesión", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
            Spacer(modifier = Modifier.height(32.dp))

            CampoDeTextoEstilizado(
                valor = uiState.email,
                enCambioDeValor = { loginViewModel.onEmailCambiado(it) },
                etiqueta = "Correo Electrónico"
            )

            Spacer(modifier = Modifier.height(16.dp))

            CampoDeTextoEstilizado(
                valor = uiState.contrasena,
                enCambioDeValor = { loginViewModel.onContrasenaCambiada(it) },
                etiqueta = "Contraseña",
                transformacionVisual = PasswordVisualTransformation()
            )

            uiState.errorLogin?.let {
                error ->
                Spacer(modifier = Modifier.height(8.dp))
                Text(error, color = MaterialTheme.colorScheme.error)
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { 
                    // Al hacer clic, llamamos a iniciarSesion y le pasamos la función para actualizar la sesión
                    loginViewModel.iniciarSesion { email -> 
                        sessionViewModel.onLoginSuccess(email)
                    } 
                },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Text("Entrar", color = MaterialTheme.colorScheme.onPrimary, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(16.dp))

            TextButton(onClick = { navController.navigate("register") }) {
                Text("¿No tienes cuenta? Regístrate", color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}
