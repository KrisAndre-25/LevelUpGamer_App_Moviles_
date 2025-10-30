package com.example.levelupgamer_.data

import android.content.Context

/**
 * Contenedor de dependencias para la aplicación.
 */
interface AppContainer {
    val userRepository: UserRepository
}

class AppDataContainer(private val context: Context) : AppContainer {
    override val userRepository: UserRepository by lazy {
        OfflineUserRepository(AppDatabase.getDatabase(context).userDao())
    }
}
