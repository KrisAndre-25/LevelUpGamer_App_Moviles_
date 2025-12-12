package com.example.levelupgamer_.model

/**
 * Representa un artículo en el carrito de compras.
 * Contiene un producto y la cantidad de ese producto.
 */
data class Articulo(
    val producto: Product,
    val cantidad: Int
)
