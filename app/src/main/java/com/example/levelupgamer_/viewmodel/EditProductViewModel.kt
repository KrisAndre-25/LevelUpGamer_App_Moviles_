package com.example.levelupgamer_.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.levelupgamer_.model.Product
import com.example.levelupgamer_.repository.ProductoRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class EditProductViewModel(
    savedStateHandle: SavedStateHandle,
    private val productoRepository: ProductoRepository
) : ViewModel() {

    private val productId: Int = checkNotNull(savedStateHandle["productId"])

    private val _productState = MutableStateFlow<Product?>(null)
    val productState = _productState.asStateFlow()

    init {
        viewModelScope.launch {
            // Obtenemos el producto de la base de datos local para editar
            _productState.value = productoRepository.getProductById(productId).first()
        }
    }

    fun updateProduct(product: Product): Job {
        return viewModelScope.launch {
            // Usamos el método unificado para guardar o actualizar
            productoRepository.saveOrUpdateProduct(product)
            _productState.value = product
        }
    }
}
