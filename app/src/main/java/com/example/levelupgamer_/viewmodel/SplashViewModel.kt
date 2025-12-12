package com.example.levelupgamer_.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

enum class SessionState {
    LOADING,
    LOGGED_IN,
    LOGGED_OUT
}

class SplashViewModel(
    private val sessionViewModel: SessionViewModel
) : ViewModel() {

    private val _sessionState = MutableStateFlow(SessionState.LOADING)
    val sessionState = _sessionState.asStateFlow()

    init {
        checkSession()
    }

    private fun checkSession() {
        viewModelScope.launch {
            delay(1500L)
            sessionViewModel.usuarioActual.collect { user ->
                if (user != null) {
                    _sessionState.value = SessionState.LOGGED_IN
                } else {
                    _sessionState.value = SessionState.LOGGED_OUT
                }
            }
        }
    }

    companion object {
        fun Factory(sessionViewModel: SessionViewModel): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                SplashViewModel(sessionViewModel)
            }
        }
    }
}
