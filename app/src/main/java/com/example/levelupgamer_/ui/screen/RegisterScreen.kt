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
import com.example.levelupgamer_.viewmodel.FormularioViewModel

@Composable
fun RegisterScreen(
    navController: NavController, 
    viewModel: FormularioViewModel = viewModel(factory = FormularioViewModel.Factory)
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState.registroExitoso) {
        if (uiState.registroExitoso) {
            navController.navigate("login") {
                // Limpiamos el backstack para que el usuario no pueda volver a la pantalla de registro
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
            Text("Crear Cuenta", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
            Spacer(modifier = Modifier.height(32.dp))

            CampoDeTextoEstilizado(
                valor = uiState.email,
                enCambioDeValor = { viewModel.onEmailCambiado(it) },
                etiqueta = "Correo Electrónico",
                esError = uiState.errores?.errorEmail != null
            )
            uiState.errores?.errorEmail?.let { error ->
                Text(error, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            }

            Spacer(modifier = Modifier.height(16.dp))

            CampoDeTextoEstilizado(
                valor = uiState.contrasena,
                enCambioDeValor = { viewModel.onContrasenaCambiada(it) },
                etiqueta = "Contraseña",
                transformacionVisual = PasswordVisualTransformation(),
                esError = uiState.errores?.errorContrasena != null
            )
            uiState.errores?.errorContrasena?.let { error ->
                Text(error, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            }
            
            Spacer(modifier = Modifier.height(16.dp))

            CampoDeTextoEstilizado(
                valor = uiState.confirmarContrasena,
                enCambioDeValor = { viewModel.onConfirmarContrasenaCambiado(it) },
                etiqueta = "Confirmar Contraseña",
                transformacionVisual = PasswordVisualTransformation(),
                esError = uiState.errores?.errorConfirmarContrasena != null
            )
            uiState.errores?.errorConfirmarContrasena?.let { error ->
                Text(error, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { viewModel.registrarUsuario() },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Text("Registrarse", color = MaterialTheme.colorScheme.onPrimary, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(16.dp))

            TextButton(onClick = { navController.navigate("login") }) {
                Text("¿Ya tienes cuenta? Inicia Sesión", color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}
