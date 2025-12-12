package com.example.levelupgamer_.ui.screen

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.keyframes
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.levelupgamer_.ui.components.AppButton
import com.example.levelupgamer_.ui.components.AppTextField
import com.example.levelupgamer_.ui.components.LogoComponent
import com.example.levelupgamer_.viewmodel.LoginViewModel
import androidx.navigation.NavGraph.Companion.findStartDestination

@Composable
fun LoginScreen(
    navController: NavController,
    loginViewModel: LoginViewModel
) {
    val uiState by loginViewModel.uiState.collectAsState()

    val shake = remember { Animatable(0f) }

    LaunchedEffect(uiState.loginErrorTrigger) {
        if (uiState.loginErrorTrigger > 0) {
            shake.animateTo(
                targetValue = 0f,
                animationSpec = keyframes {
                    durationMillis = 500
                    -10f at 50; 10f at 100
                    -10f at 150; 10f at 200
                    -10f at 250; 10f at 300
                    -10f at 350; 10f at 400
                    0f at 450
                }
            )
        }
    }

    LaunchedEffect(uiState.loginExitoso) {
        if (uiState.loginExitoso) {
            navController.navigate("catalog") {
                popUpTo(navController.graph.findStartDestination().id) {
                    inclusive = true
                }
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

            Column(modifier = Modifier.offset(x = shake.value.dp)) {
                AppTextField(
                    modifier = Modifier.testTag("EmailField"),
                    value = uiState.email,
                    onValueChange = { loginViewModel.onEmailCambiado(it) },
                    label = "Correo Electrónico",
                    keyboardType = KeyboardType.Email
                )

                Spacer(modifier = Modifier.height(16.dp))

                AppTextField(
                    modifier = Modifier.testTag("PasswordField"),
                    value = uiState.contrasena,
                    onValueChange = { loginViewModel.onContrasenaCambiada(it) },
                    label = "Contraseña",
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardType = KeyboardType.Password
                )
            }

            uiState.errorLogin?.let {
                error ->
                Spacer(modifier = Modifier.height(8.dp))
                Text(error, color = MaterialTheme.colorScheme.error)
            }

            Spacer(modifier = Modifier.height(32.dp))

            AppButton(
                modifier = Modifier.testTag("LoginButton"),
                text = "Entrar",
                onClick = { loginViewModel.iniciarSesion() }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Navegación simple al registro para poder volver atrás
            TextButton(onClick = { navController.navigate("register") }) {
                Text("¿No tienes cuenta? Regístrate", color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}
