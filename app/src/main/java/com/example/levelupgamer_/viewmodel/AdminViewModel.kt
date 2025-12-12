package com.example.levelupgamer_.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.levelupgamer_.model.Product
import com.example.levelupgamer_.repository.ProductoRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface ProductsUiState {
    object Loading : ProductsUiState
    data class Success(val products: List<Product>) : ProductsUiState
    data class Error(val message: String) : ProductsUiState
}

class AdminViewModel(private val productoRepository: ProductoRepository) : ViewModel() {

    val uiState: StateFlow<ProductsUiState> = productoRepository.hybridProducts
        .map<List<Product>, ProductsUiState> { ProductsUiState.Success(it) }
        .catch { emit(ProductsUiState.Error(it.message ?: "Unknown Error")) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = ProductsUiState.Loading
        )

    fun addProduct(name: String, price: Double, description: String, category: String, imageUrl: String) {
        viewModelScope.launch {
            val newProduct = Product(
                name = name,
                price = price,
                description = description,
                category = category,
                image = imageUrl
            )
            productoRepository.saveOrUpdateProduct(newProduct)
        }
    }
    
    fun updateProduct(product: Product) {
        viewModelScope.launch {
            productoRepository.saveOrUpdateProduct(product)
        }
    }

    // --- FUNCIÓN DE ELIMINAR AÑADIDA AQUÍ ---
    fun deleteProduct(productId: Int) {
        viewModelScope.launch {
            productoRepository.deleteProduct(productId)
        }
    }
}
