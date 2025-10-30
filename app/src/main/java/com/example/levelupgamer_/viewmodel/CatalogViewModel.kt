package com.example.levelupgamer_.viewmodel

import androidx.lifecycle.ViewModel
import com.example.levelupgamer_.R // Importación añadida
import com.example.levelupgamer_.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class CatalogViewModel : ViewModel() {

    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products: StateFlow<List<Product>> = _products

    init {
        _products.value = obtenerProductosDeEjemplo()
    }

    private fun obtenerProductosDeEjemplo(): List<Product> {
        return listOf(
            Product(
                name = "Juego de Cartas Gamer",
                category = "JUEGOS DE MESA",
                price = "$24.990",
                description = "Un emocionante juego de cartas con temática gamer.",
                imageRes = R.drawable.cartasgamer // Nombre consistente con el archivo
            ),
            Product(
                name = "Headset Gamer",
                category = "AUDIO",
                price = "$49.990",
                description = "Auriculares gamer con sonido envolvente y micrófono integrado.",
                imageRes = R.drawable.headset_gamer
            ),
            Product(
                name = "Mouse RGB",
                category = "PERIFÉRICOS",
                price = "$29.990",
                description = "Mouse gamer de alta precisión con iluminación RGB personalizable.",
                imageRes = R.drawable.mouse_gamer
            )
        )
    }
}
