package com.example.levelupgamer_.model

/**
 * Representa el estado de la UI para la pantalla de registro.
 */
data class FormularioUiState(
    val email: String = "",
    val contrasena: String = "",
    val confirmarContrasena: String = "",
    val errores: ErroresFormulario? = null,
    val registroExitoso: Boolean = false
)
