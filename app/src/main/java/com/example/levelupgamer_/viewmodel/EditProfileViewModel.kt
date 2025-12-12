package com.example.levelupgamer_.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.levelupgamer_.LevelUpApplication
import com.example.levelupgamer_.data.UsuarioDao
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class EditProfileUiState(
    val nombre: String = "",
    val email: String = "",
    val contrasena: String = "",
    val confirmarContrasena: String = "",
    val error: String? = null,
    val exito: Boolean = false
)

class EditProfileViewModel(
    private val application: Application,
    private val usuarioDao: UsuarioDao,
    private val sessionViewModel: SessionViewModel
) : AndroidViewModel(application) {

    private val _uiState = MutableStateFlow(EditProfileUiState())
    val uiState: StateFlow<EditProfileUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            sessionViewModel.usuarioActual.first()?.let {
                _uiState.update {
                    currentState ->
                    currentState.copy(nombre = it.nombre, email = it.email)
                }
            }
        }
    }

    fun onNombreChange(nombre: String) {
        _uiState.update { it.copy(nombre = nombre) }
    }

    fun onEmailChange(email: String) {
        _uiState.update { it.copy(email = email) }
    }

    fun onContrasenaChange(contrasena: String) {
        _uiState.update { it.copy(contrasena = contrasena) }
    }

    fun onConfirmarContrasenaChange(confirmar: String) {
        _uiState.update { it.copy(confirmarContrasena = confirmar) }
    }

    fun resetSuccessState() {
        _uiState.update { it.copy(exito = false) }
    }

    fun guardarCambios() {
        _uiState.update { it.copy(error = null, exito = false) }

        val currentState = _uiState.value

        if (currentState.nombre.isBlank() || currentState.email.isBlank()) {
            _uiState.update { it.copy(error = "El nombre y el email no pueden estar vacíos") }
            return
        }

        if (currentState.contrasena.isNotEmpty() && currentState.contrasena != currentState.confirmarContrasena) {
            _uiState.update { it.copy(error = "Las contraseñas no coinciden") }
            return
        }

        viewModelScope.launch {
            val usuarioActual = sessionViewModel.usuarioActual.value
            if (usuarioActual != null) {
                val usuarioActualizado = usuarioActual.copy(
                    nombre = currentState.nombre.trim(),
                    email = currentState.email.trim(),
                    contrasena = if (currentState.contrasena.isNotEmpty()) currentState.contrasena else usuarioActual.contrasena
                )

                usuarioDao.actualizar(usuarioActualizado)
                sessionViewModel.onLoginSuccess(usuarioActualizado)
                
                _uiState.update { it.copy(exito = true) }
            }
        }
    }

    companion object {
        fun Factory(sessionViewModel: SessionViewModel): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as LevelUpApplication)
                val usuarioDao = application.container.usuarioDao
                EditProfileViewModel(application, usuarioDao, sessionViewModel)
            }
        }
    }
}
