package com.example.levelupgamer_.utils

import java.text.NumberFormat
import java.util.Locale

/**
 * Formatea un valor Double al formato de pesos chilenos (CLP).
 * Ejemplo: 69990.0 se convierte en "$69.990".
 */
fun Double.toChileanPesos(): String {
    val format = NumberFormat.getCurrencyInstance(Locale("es", "CL"))
    return try {
        format.format(this)
    } catch (e: Exception) {
        "$0"
    }
}
