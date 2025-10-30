package com.example.levelupgamer_.model

import androidx.annotation.DrawableRes

data class Product(
    val name: String,
    val category: String,
    val price: String,
    val description: String,
    @DrawableRes val imageRes: Int // Cambiado a Int para recursos drawable
)
