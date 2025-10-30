package com.example.levelupgamer_.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class SessionViewModel : ViewModel() {
    private val _currentUserEmail = MutableStateFlow<String?>(null)
    val currentUserEmail = _currentUserEmail.asStateFlow()

    fun onLoginSuccess(email: String) {
        _currentUserEmail.value = email
    }

    fun onLogout() {
        _currentUserEmail.value = null
    }
}
