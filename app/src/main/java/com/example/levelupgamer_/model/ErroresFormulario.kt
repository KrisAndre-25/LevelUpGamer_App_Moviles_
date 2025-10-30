package com.example.levelupgamer_.model

/**
 * Define los posibles errores de validación en el formulario de registro.
 */
data class ErroresFormulario(
    val errorEmail: String? = null,
    val errorContrasena: String? = null,
    val errorConfirmarContrasena: String? = null
)
