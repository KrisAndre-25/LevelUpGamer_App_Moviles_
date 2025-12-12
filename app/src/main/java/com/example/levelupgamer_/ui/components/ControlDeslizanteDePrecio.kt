package com.example.levelupgamer_.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.levelupgamer_.ui.theme.LevelUpGamer_Theme

@Composable
fun ControlDeslizanteDePrecio(
    precio: Float,
    enCambioDePrecio: (Float) -> Unit,
    modificador: Modifier = Modifier
) {
    Column(modifier = modificador.fillMaxWidth()) {
        Text(
            text = "Rango de Precio: $${String.format("%.2f", precio)}",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
        Slider(
            value = precio,
            onValueChange = enCambioDePrecio,
            valueRange = 0f..100f,
            colors = SliderDefaults.colors(
                thumbColor = MaterialTheme.colorScheme.primary,
                activeTrackColor = MaterialTheme.colorScheme.primary,
                inactiveTrackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.24f)
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun VistaPreviaControlDeslizanteDePrecio() {
    LevelUpGamer_Theme {
        ControlDeslizanteDePrecio(precio = 50f, enCambioDePrecio = {})
    }
}
