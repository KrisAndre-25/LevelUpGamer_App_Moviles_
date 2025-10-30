package com.example.levelupgamer_.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.VisualTransformation

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CampoDeTextoEstilizado(
    valor: String,
    enCambioDeValor: (String) -> Unit,
    etiqueta: String,
    modificador: Modifier = Modifier,
    transformacionVisual: VisualTransformation = VisualTransformation.None,
    esError: Boolean = false
) {
    OutlinedTextField(
        value = valor,
        onValueChange = enCambioDeValor,
        label = { Text(etiqueta) },
        modifier = modificador.fillMaxWidth(),
        visualTransformation = transformacionVisual,
        isError = esError,
        singleLine = true,
        colors = TextFieldDefaults.colors(
            unfocusedTextColor = MaterialTheme.colorScheme.onBackground,
            focusedTextColor = MaterialTheme.colorScheme.onBackground,
            cursorColor = MaterialTheme.colorScheme.primary,
            focusedIndicatorColor = MaterialTheme.colorScheme.primary,
            unfocusedIndicatorColor = Color.Gray,
            errorIndicatorColor = MaterialTheme.colorScheme.error,
            unfocusedContainerColor = Color.Transparent,
            focusedContainerColor = Color.Transparent
        )
    )
}
