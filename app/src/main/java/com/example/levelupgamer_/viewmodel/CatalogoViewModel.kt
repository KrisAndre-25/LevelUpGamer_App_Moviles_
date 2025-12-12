package com.example.levelupgamer_.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.levelupgamer_.LevelUpApplication
import com.example.levelupgamer_.model.Product
import com.example.levelupgamer_.repository.ProductoRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class CatalogoViewModel(private val productoRepository: ProductoRepository) : ViewModel() {

    val products: StateFlow<ProductsUiState> = productoRepository.hybridProducts
        .map<List<Product>, ProductsUiState> { ProductsUiState.Success(it) }
        .catch { emit(ProductsUiState.Error(it.message ?: "Unknown Error")) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = ProductsUiState.Loading
        )

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as LevelUpApplication)
                val productoRepository = application.container.productoRepository
                CatalogoViewModel(productoRepository)
            }
        }
    }
}
