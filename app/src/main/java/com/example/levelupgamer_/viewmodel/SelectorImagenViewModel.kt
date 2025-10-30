package com.example.levelupgamer_.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class SelectorImagenViewModel : ViewModel() {
    private val _uriImagen = MutableStateFlow<String?>(null)
    val uriImagen = _uriImagen.asStateFlow()

    fun asignarUriImagen(uri: String?) {
        _uriImagen.value = uri
    }
}
