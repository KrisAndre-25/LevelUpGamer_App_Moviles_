package com.example.levelupgamer_.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.levelupgamer_.LevelUpApplication
import com.example.levelupgamer_.model.NewsArticle
import com.example.levelupgamer_.model.NewsSource
import com.example.levelupgamer_.repository.NewsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.IOException

// Estado de la UI para la pantalla de noticias
data class NewsUiState(
    val articles: List<NewsArticle> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class NewsViewModel(private val newsRepository: NewsRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(NewsUiState())
    val uiState: StateFlow<NewsUiState> = _uiState.asStateFlow()

    init {
        loadNews()
    }

    fun loadNews() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) } // Limpiar errores al recargar
            try {
                val articles = newsRepository.getNews()

                if (articles.isEmpty()) {
                    // Si la API devuelve una lista vacía, mostramos un mensaje en lugar de las noticias de respaldo
                     _uiState.update {
                        it.copy(isLoading = false, errorMessage = "No se encontraron noticias.")
                    }
                } else {
                    _uiState.update {
                        it.copy(articles = articles, isLoading = false)
                    }
                }
            } catch (e: IOException) {
                // Si hay un error de red, lo mostramos
                _uiState.update {
                    it.copy(isLoading = false, errorMessage = "Error de conexión: ${e.message}")
                }
            } catch (e: Exception) {
                // Para otros errores, mostramos el mensaje de la excepción real
                _uiState.update {
                    it.copy(isLoading = false, errorMessage = "Error: ${e.message}")
                }
            }
        }
    }

    fun dismissError() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as LevelUpApplication)
                val newsRepository = application.container.newsRepository
                NewsViewModel(newsRepository = newsRepository)
            }
        }
    }
}
