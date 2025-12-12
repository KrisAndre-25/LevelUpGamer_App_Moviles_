package com.example.levelupgamer_.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.levelupgamer_.ui.components.AppButton
import com.example.levelupgamer_.ui.components.AppTextField
import com.example.levelupgamer_.ui.components.LogoComponent
import com.example.levelupgamer_.viewmodel.FormularioViewModel

@Composable
fun RegisterScreen(
    navController: NavController,
    formularioViewModel: FormularioViewModel = viewModel(factory = FormularioViewModel.Factory)
) {
    val uiState by formularioViewModel.uiState.collectAsState()

    LaunchedEffect(uiState.registroExitoso) {
        if (uiState.registroExitoso) {
            // Navega al login y limpia la pila para no volver al registro
            navController.navigate("login") {
                popUpTo(navController.graph.startDestinationId) { inclusive = true }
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
            LogoComponent()
            Spacer(modifier = Modifier.height(32.dp))

            AppTextField(
                value = uiState.nombre,
                onValueChange = { formularioViewModel.onNombreCambiado(it) },
                label = "Nombre"
            )

            Spacer(modifier = Modifier.height(16.dp))

            AppTextField(
                value = uiState.email,
                onValueChange = { formularioViewModel.onEmailCambiado(it) },
                label = "Correo Electrónico",
                keyboardType = KeyboardType.Email
            )

            Spacer(modifier = Modifier.height(16.dp))

            AppTextField(
                value = uiState.contrasena,
                onValueChange = { formularioViewModel.onContrasenaCambiada(it) },
                label = "Contraseña",
                visualTransformation = PasswordVisualTransformation(),
                keyboardType = KeyboardType.Password
            )

            uiState.errorRegistro?.let {
                error ->
                Spacer(modifier = Modifier.height(8.dp))
                Text(error, color = MaterialTheme.colorScheme.error)
            }

            Spacer(modifier = Modifier.height(32.dp))

            AppButton(
                text = "Registrarse",
                onClick = { formularioViewModel.registrarUsuario() }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Navegación simple al login para poder volver atrás
            TextButton(onClick = { navController.navigate("login") }) {
                Text("¿Ya tienes cuenta? Inicia Sesión", color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}
