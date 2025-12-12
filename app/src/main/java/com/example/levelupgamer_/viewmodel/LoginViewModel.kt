package com.example.levelupgamer_.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.levelupgamer_.LevelUpApplication
import com.example.levelupgamer_.data.UsuarioDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

data class LoginUiState(
    val email: String = "",
    val contrasena: String = "",
    val loginExitoso: Boolean = false,
    val errorLogin: String? = null,
    val loginErrorTrigger: Int = 0
)

class LoginViewModel(
    application: Application,
    private val usuarioDao: UsuarioDao,
    private val sessionViewModel: SessionViewModel
) : AndroidViewModel(application) {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState = _uiState.asStateFlow()

    fun onEmailCambiado(email: String) {
        _uiState.update { it.copy(email = email) }
    }

    fun onContrasenaCambiada(contrasena: String) {
        _uiState.update { it.copy(contrasena = contrasena) }
    }

    fun resetState() {
        _uiState.value = LoginUiState()
    }

    fun iniciarSesion() {
        viewModelScope.launch {
            val emailLimpio = _uiState.value.email.trim()
            if (emailLimpio.isEmpty()) {
                _uiState.update { it.copy(
                    errorLogin = "El email no puede estar vacío",
                    loginErrorTrigger = it.loginErrorTrigger + 1
                ) }
                return@launch
            }

            val user = withContext(Dispatchers.IO) {
                usuarioDao.getUsuarioPorEmail(emailLimpio)
            }

            if (user == null) {
                _uiState.update { it.copy(
                    errorLogin = "Usuario no encontrado",
                    loginErrorTrigger = it.loginErrorTrigger + 1
                ) }
            } else if (user.contrasena != _uiState.value.contrasena) {
                _uiState.update { it.copy(
                    errorLogin = "Contraseña incorrecta",
                    loginErrorTrigger = it.loginErrorTrigger + 1
                ) }
            } else {
                sessionViewModel.onLoginSuccess(user)

                _uiState.update {
                    it.copy(
                        loginExitoso = true,
                        errorLogin = null
                    )
                }
            }
        }
    }

    companion object {
        fun Factory(sessionViewModel: SessionViewModel): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as LevelUpApplication)
                val usuarioDao = application.container.usuarioDao
                LoginViewModel(application, usuarioDao, sessionViewModel)
            }
        }
    }
}
