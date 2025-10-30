package com.example.levelupgamer_.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.levelupgamer_.model.CartItem
import com.example.levelupgamer_.model.User

@Database(entities = [User::class, CartItem::class], version = 3, exportSchema = false) // Versión incrementada
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun cartDao(): CartDao

    companion object {
        @Volatile
        private var Instance: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, AppDatabase::class.java, "app_database")
                    .fallbackToDestructiveMigration() // Esto borrará la base de datos antigua y creará la nueva
                    .build()
                    .also { Instance = it }
            }
        }
    }
}
