package com.example.levelupgamer_.model

data class CartProduct(
    val id: String, // Usamos String para que sea flexible
    val title: String,
    val price: Double,
    val image: Any, // Puede ser una URL (String) o un recurso (Int)
    val category: String,
    val description: String
)
