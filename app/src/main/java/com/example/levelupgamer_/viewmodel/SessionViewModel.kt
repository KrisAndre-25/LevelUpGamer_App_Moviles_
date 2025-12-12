package com.example.levelupgamer_.viewmodel

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.levelupgamer_.LevelUpApplication
import com.example.levelupgamer_.model.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class SessionViewModel(application: Application) : AndroidViewModel(application) {
    private val _usuarioActual = MutableStateFlow<User?>(null)
    val usuarioActual = _usuarioActual.asStateFlow()

    private val sharedPreferences = application.getSharedPreferences("LevelUpPrefs", Context.MODE_PRIVATE)

    init {
        viewModelScope.launch {
            _usuarioActual.value = getUserProfile()
        }
    }

    fun onLoginSuccess(user: User) {
        _usuarioActual.value = user
        saveUserProfile(user)
    }

    fun logout() {
        _usuarioActual.value = null
        clearSession()
    }

    private fun saveUserProfile(user: User) {
        viewModelScope.launch(Dispatchers.IO) {
            val editor = sharedPreferences.edit()
            val userJson = Json.encodeToString(user)
            editor.putString("user_profile", userJson)
            editor.commit()
        }
    }

    private suspend fun getUserProfile(): User? = withContext(Dispatchers.IO) {
        val userJson = sharedPreferences.getString("user_profile", null)
        if (userJson != null) {
            try {
                Json.decodeFromString<User>(userJson)
            } catch (e: Exception) {
                null
            }
        } else {
            null
        }
    }

    private fun clearSession() {
        viewModelScope.launch(Dispatchers.IO) {
            val editor = sharedPreferences.edit()
            editor.remove("user_profile")
            editor.commit()
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as LevelUpApplication)
                SessionViewModel(application)
            }
        }
    }
}
