package com.example.levelupgamer_.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_items")
data class CartItem(
    @PrimaryKey
    val id: String,
    val name: String,
    val price: Double,
    var quantity: Int,
    val imageResId: Int = 0 // Corregido
)
