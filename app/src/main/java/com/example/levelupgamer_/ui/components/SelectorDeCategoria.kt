package com.example.levelupgamer_.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SelectorDeCategoria(
    categorias: List<String>,
    categoriaSeleccionada: String,
    enCategoriaSeleccionada: (String) -> Unit
) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 16.dp)
    ) {
        items(categorias) {
            categoria ->
            Button(
                onClick = { enCategoriaSeleccionada(categoria) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (categoria == categoriaSeleccionada) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
                    contentColor = if (categoria == categoriaSeleccionada) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                )
            ) {
                Text(categoria)
            }
        }
    }
}