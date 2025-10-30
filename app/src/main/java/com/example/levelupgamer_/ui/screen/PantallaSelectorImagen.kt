package com.example.levelupgamer_.ui.screen

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.levelupgamer_.viewmodel.SelectorImagenViewModel

@Composable
fun PantallaSelectorImagen(
    viewModel: SelectorImagenViewModel = viewModel()
) {
    val lanzadorGaleria = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        viewModel.asignarUriImagen(uri?.toString())
    }

    Column {
        Button(onClick = { lanzadorGaleria.launch("image/*") }) {
            Text("Seleccionar Imagen")
        }

        viewModel.uriImagen?.let { uri ->
            AsyncImage(
                model = uri,
                contentDescription = "Imagen seleccionada",
                modifier = Modifier.size(200.dp)
            )
        }
    }
}
