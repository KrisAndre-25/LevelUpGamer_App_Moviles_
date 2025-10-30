package com.example.levelupgamer_.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.levelupgamer_.LevelUpApplication
import com.example.levelupgamer_.data.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LoginUiState(
    val email: String = "",
    val contrasena: String = "",
    val loginExitoso: Boolean = false,
    val errorLogin: String? = null
)

class LoginViewModel(private val userRepository: UserRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState = _uiState.asStateFlow()

    fun onEmailCambiado(email: String) {
        _uiState.update { it.copy(email = email) }
    }

    fun onContrasenaCambiada(contrasena: String) {
        _uiState.update { it.copy(contrasena = contrasena) }
    }

    fun iniciarSesion(onLoginSuccess: (String) -> Unit) { // Se añade un callback
        viewModelScope.launch {
            val emailLimpio = _uiState.value.email.trim()
            if (emailLimpio.isEmpty()) {
                _uiState.update { it.copy(errorLogin = "El email no puede estar vacío") }
                return@launch
            }

            val user = userRepository.getUserByEmail(emailLimpio)
            if (user == null) {
                _uiState.update { it.copy(errorLogin = "Usuario no encontrado") }
            } else if (user.contrasena != _uiState.value.contrasena) {
                _uiState.update { it.copy(errorLogin = "Contraseña incorrecta") }
            } else {
                // Si el login es exitoso, llamamos al callback
                onLoginSuccess(emailLimpio)
                _uiState.update { it.copy(loginExitoso = true, errorLogin = null) }
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as LevelUpApplication)
                val userRepository = application.container.userRepository
                LoginViewModel(userRepository = userRepository)
            }
        }
    }
}
