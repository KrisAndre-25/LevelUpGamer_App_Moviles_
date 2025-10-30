package com.example.levelupgamer_.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.levelupgamer_.data.AppDatabase
import com.example.levelupgamer_.model.CartItem
import com.example.levelupgamer_.model.Product
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CartViewModel(application: Application) : AndroidViewModel(application) {

    private val cartDao = AppDatabase.getDatabase(application).cartDao()

    val cartUiState: StateFlow<CartUiState> = cartDao.getAllItems()
        .map { items -> CartUiState(items) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = CartUiState()
        )

    fun addProduct(product: Product) {
        viewModelScope.launch {
            val existingItem = cartDao.getItem(product.name)
            if (existingItem != null) {
                val updatedItem = existingItem.copy(quantity = existingItem.quantity + 1)
                cartDao.update(updatedItem)
            } else {
                val newItem = CartItem(
                    id = product.name,
                    name = product.name,
                    price = product.price.replace("$", "").replace(".", "").toDouble(),
                    quantity = 1,
                    imageResId = product.imageRes // Corregido
                )
                cartDao.insert(newItem)
            }
        }
    }

    fun increaseQuantity(item: CartItem) {
        viewModelScope.launch {
            val updatedItem = item.copy(quantity = item.quantity + 1)
            cartDao.update(updatedItem)
        }
    }

    fun decreaseQuantity(item: CartItem) {
        viewModelScope.launch {
            if (item.quantity > 1) {
                val updatedItem = item.copy(quantity = item.quantity - 1)
                cartDao.update(updatedItem)
            } else {
                cartDao.delete(item.id)
            }
        }
    }

    fun clearCart() {
        viewModelScope.launch {
            cartDao.deleteAll()
        }
    }
}

data class CartUiState(
    val items: List<CartItem> = emptyList(),
    val total: Double = items.sumOf { it.price * it.quantity }
)
