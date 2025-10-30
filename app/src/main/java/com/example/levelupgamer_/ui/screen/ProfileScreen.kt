package com.example.levelupgamer_.ui.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.levelupgamer_.viewmodel.SelectorImagenViewModel
import com.example.levelupgamer_.viewmodel.SessionViewModel

@Composable
fun ProfileScreen(
    navController: NavController,
    selectorImagenViewModel: SelectorImagenViewModel = viewModel(),
    sessionViewModel: SessionViewModel // Recibimos el SessionViewModel
) {
    val imagenUri by selectorImagenViewModel.uriImagen.collectAsState()
    val userEmail by sessionViewModel.currentUserEmail.collectAsState()

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            if (imagenUri == null) {
                Box(
                    modifier = Modifier
                        .size(120.dp)
                        .clip(CircleShape)
                        .background(Color.Gray),
                    contentAlignment = Alignment.Center
                ) {
                    Text("IMG", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                }
            } else {
                AsyncImage(
                    model = imagenUri,
                    contentDescription = "Imagen de perfil seleccionada",
                    modifier = Modifier
                        .size(120.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            TextButton(onClick = { navController.navigate("image_picker") }) {
                Text("Cambiar Foto")
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(userEmail ?: "Nombre de Usuario", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
            Spacer(modifier = Modifier.height(8.dp))

            Text(userEmail ?: "usuario@email.com", fontSize = 16.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { navController.navigate("location") },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.8f))
            ) {
                Text("Ver Mi Ubicación", color = MaterialTheme.colorScheme.onPrimary)
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = { 
                    sessionViewModel.onLogout()
                    navController.navigate("login") { 
                        popUpTo("login") { inclusive = true }
                    }
                 },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary)
            ) {
                Text("Cerrar Sesión", color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}
