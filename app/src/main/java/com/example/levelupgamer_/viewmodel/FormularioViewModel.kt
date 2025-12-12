package com.example.levelupgamer_.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.levelupgamer_.LevelUpApplication
import com.example.levelupgamer_.data.UsuarioDao
import com.example.levelupgamer_.model.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class FormularioUiState(
    val nombre: String = "",
    val email: String = "",
    val contrasena: String = "",
    val registroExitoso: Boolean = false,
    val errorRegistro: String? = null
)

class FormularioViewModel(private val usuarioDao: UsuarioDao) : ViewModel() {

    private val _uiState = MutableStateFlow(FormularioUiState())
    val uiState = _uiState.asStateFlow()

    fun onNombreCambiado(nombre: String) {
        _uiState.update { it.copy(nombre = nombre) }
    }

    fun onEmailCambiado(email: String) {
        _uiState.update { it.copy(email = email) }
    }

    fun onContrasenaCambiada(contrasena: String) {
        _uiState.update { it.copy(contrasena = contrasena) }
    }

    fun registrarUsuario() {
        viewModelScope.launch {
            val nombre = _uiState.value.nombre.trim()
            val email = _uiState.value.email.trim()

            if (nombre.isEmpty() || email.isEmpty() || _uiState.value.contrasena.isEmpty()) {
                _uiState.update { it.copy(errorRegistro = "Todos los campos son obligatorios") }
                return@launch
            }

            // El DAO ya no es nulo, así que la app no debería cerrarse
            val existingUser = usuarioDao.getUsuarioPorEmail(email)
            if (existingUser != null) {
                _uiState.update { it.copy(errorRegistro = "El correo electrónico ya está en uso") }
            } else {
                val newUser = User(email = email, nombre = nombre, contrasena = _uiState.value.contrasena)
                usuarioDao.insertUser(newUser)
                _uiState.update { it.copy(registroExitoso = true, errorRegistro = null) }
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as LevelUpApplication)
                // Corregido: Obtenemos el DAO desde el contenedor de dependencias
                val usuarioDao = application.container.usuarioDao 
                FormularioViewModel(usuarioDao = usuarioDao)
            }
        }
    }
}
