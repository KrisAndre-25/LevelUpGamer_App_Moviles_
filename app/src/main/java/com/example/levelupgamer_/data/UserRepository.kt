package com.example.levelupgamer_.data

import com.example.levelupgamer_.model.User

/**
 * Repositorio que maneja las operaciones de datos para los Usuarios.
 */
interface UserRepository {
    suspend fun insertUser(user: User)
}

class OfflineUserRepository(private val userDao: UserDao) : UserRepository {
    override suspend fun insertUser(user: User) = userDao.insert(user)
}
