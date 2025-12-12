package com.example.levelupgamer_.viewmodel

import androidx.lifecycle.ViewModel
import com.example.levelupgamer_.model.ApiProduct
import com.example.levelupgamer_.model.CartProduct
import com.example.levelupgamer_.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class CartUiState(
    val products: List<CartProduct> = emptyList(),
    val totalPrice: Double = 0.0,
    val showSuccessMessage: Boolean = false // Nuevo estado para el mensaje
)

class CartViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(CartUiState())
    val uiState: StateFlow<CartUiState> = _uiState.asStateFlow()

    fun addToCart(product: Product) {
        val cartProduct = CartProduct(
            id = product.name, // O algún identificador único que tengas
            title = product.name,
            price = product.price, // El precio ya es un Double
            image = product.image, // Se usa el campo de imagen correcto
            category = product.category,
            description = product.description
        )
        performAddToCart(cartProduct)
    }

    fun addToCart(product: ApiProduct) {
        val cartProduct = CartProduct(
            id = product.id.toString(),
            title = product.title,
            price = product.price,
            image = product.image,
            category = product.category,
            description = product.description
        )
        performAddToCart(cartProduct)
    }

    private fun performAddToCart(product: CartProduct) {
        _uiState.update {
            currentState ->
            val updatedProducts = currentState.products + product
            val newTotalPrice = updatedProducts.sumOf { it.price }
            currentState.copy(
                products = updatedProducts,
                totalPrice = newTotalPrice
            )
        }
    }

    fun removeFromCart(product: CartProduct) {
        _uiState.update {
            currentState ->
            val updatedProducts = currentState.products.filterNot { it.id == product.id }
            val newTotalPrice = updatedProducts.sumOf { it.price }
            currentState.copy(
                products = updatedProducts,
                totalPrice = newTotalPrice
            )
        }
    }

    // Nueva función para simular la compra
    fun checkout() {
        _uiState.update {
            it.copy(
                products = emptyList(),
                totalPrice = 0.0,
                showSuccessMessage = true
            )
        }
    }

    // Nueva función para ocultar el mensaje de éxito
    fun dismissSuccessMessage() {
        _uiState.update {
            it.copy(showSuccessMessage = false)
        }
    }
}
