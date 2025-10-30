package com.example.levelupgamer_.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.levelupgamer_.LevelUpApplication
import com.example.levelupgamer_.data.UserRepository
import com.example.levelupgamer_.model.ErroresFormulario
import com.example.levelupgamer_.model.FormularioUiState
import com.example.levelupgamer_.model.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.regex.Pattern

class FormularioViewModel(private val userRepository: UserRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(FormularioUiState())
    val uiState: StateFlow<FormularioUiState> = _uiState.asStateFlow()

    private val EMAIL_REGEX = Pattern.compile("[a-zA-Z0-9+._%\\-]{1,256}@[a-zA-Z0-9][a-zA-Z0-9-]{0,64}(\\.[a-zA-Z0-9][a-zA-Z0-9-]{0,25})+")

    fun onEmailCambiado(email: String) {
        _uiState.update { it.copy(email = email) }
    }

    fun onContrasenaCambiada(contrasena: String) {
        _uiState.update { it.copy(contrasena = contrasena) }
    }

    fun onConfirmarContrasenaCambiado(confirmarContrasena: String) {
        _uiState.update { it.copy(confirmarContrasena = confirmarContrasena) }
    }

    fun registrarUsuario() {
        // Se limpian los espacios del email antes de validar y guardar
        val emailLimpio = _uiState.value.email.trim()
        _uiState.update { it.copy(email = emailLimpio) }

        viewModelScope.launch {
            if (validarFormulario()) {
                userRepository.insertUser(
                    User(
                        email = emailLimpio,
                        contrasena = _uiState.value.contrasena
                    )
                )
                _uiState.update { it.copy(registroExitoso = true) }
            }
        }
    }

    private fun validarFormulario(): Boolean {
        val email = _uiState.value.email
        val contrasena = _uiState.value.contrasena
        val confirmarContrasena = _uiState.value.confirmarContrasena

        val errores = ErroresFormulario(
            errorEmail = if (!EMAIL_REGEX.matcher(email).matches()) "El correo no es válido" else null,
            errorContrasena = if (contrasena.length < 6) "La contraseña debe tener al menos 6 caracteres" else null,
            errorConfirmarContrasena = if (contrasena != confirmarContrasena) "Las contraseñas no coinciden" else null
        )

        _uiState.update { it.copy(errores = errores) }

        return errores.errorEmail == null && errores.errorContrasena == null && errores.errorConfirmarContrasena == null
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as LevelUpApplication)
                val userRepository = application.container.userRepository
                FormularioViewModel(userRepository = userRepository)
            }
        }
    }
}
