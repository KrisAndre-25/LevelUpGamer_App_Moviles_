package com.example.levelupgamer_.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.levelupgamer_.ui.components.AppButton
import com.example.levelupgamer_.ui.components.AppTextField
import com.example.levelupgamer_.viewmodel.EditProfileViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditProfileScreen(
    navController: NavController,
    editProfileViewModel: EditProfileViewModel
) {
    val uiState by editProfileViewModel.uiState.collectAsState()

    LaunchedEffect(uiState.exito) {
        if (uiState.exito) {
            navController.popBackStack()
            editProfileViewModel.resetSuccessState()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Gestionar Perfil") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            AppTextField(
                value = uiState.nombre,
                onValueChange = { editProfileViewModel.onNombreChange(it) },
                label = "Nombre"
            )
            Spacer(modifier = Modifier.height(16.dp))
            AppTextField(
                value = uiState.email,
                onValueChange = { editProfileViewModel.onEmailChange(it) },
                label = "Correo Electrónico",
                keyboardType = KeyboardType.Email
            )
            Spacer(modifier = Modifier.height(16.dp))
            AppTextField(
                value = uiState.contrasena,
                onValueChange = { editProfileViewModel.onContrasenaChange(it) },
                label = "Nueva Contraseña (opcional)",
                visualTransformation = PasswordVisualTransformation(),
                keyboardType = KeyboardType.Password
            )
            Spacer(modifier = Modifier.height(16.dp))
            AppTextField(
                value = uiState.confirmarContrasena,
                onValueChange = { editProfileViewModel.onConfirmarContrasenaChange(it) },
                label = "Confirmar Contraseña",
                visualTransformation = PasswordVisualTransformation(),
                keyboardType = KeyboardType.Password
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Mensajes de error o éxito
            uiState.error?.let {
                Text(it, color = MaterialTheme.colorScheme.error)
                Spacer(modifier = Modifier.height(16.dp))
            }
            if (uiState.exito) {
                Text("¡Cambios guardados!", color = Color.Green)
                Spacer(modifier = Modifier.height(16.dp))
            }

            AppButton(
                text = "Guardar Cambios",
                onClick = { editProfileViewModel.guardarCambios() }
            )
        }
    }
}
