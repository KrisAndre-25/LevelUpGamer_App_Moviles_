package com.example.levelupgamer_.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.levelupgamer_.model.Product
import com.example.levelupgamer_.model.User
import java.util.concurrent.Executors

@Database(entities = [User::class, Product::class], version = 4, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun usuarioDao(): UsuarioDao
    abstract fun productoDao(): ProductoDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "levelup_database_v3" // Se cambia el nombre para forzar la recreación
                )
                .fallbackToDestructiveMigration()
                .addCallback(object : Callback() {
                    override fun onCreate(db: SupportSQLiteDatabase) {
                        super.onCreate(db)
                        // Usando un Executor para ejecutar las inserciones iniciales de forma segura
                        Executors.newSingleThreadExecutor().execute {
                            db.execSQL("INSERT INTO products (name, price, image, description, category) VALUES ('Notebook Gamer TUF GAMING', 2499990.0, 'https://http2.mlstatic.com/D_NQ_NP_889341-MLC52834339430_122022-O.webp', 'Domina el campo de batalla con el tuf gaming.', 'Notebooks')")
                            db.execSQL("INSERT INTO products (name, price, image, description, category) VALUES ('Teclado Mecanico PRO X', 149990.0, 'https://resource.logitechg.com/w_600,h_600,c_limit,q_auto,f_auto,dpr_1.0/d_transparent.gif/content/dam/gaming/en/products/pro-x-keyboard/pro-x-keyboard-gallery-1.png', 'El teclado mecánico PRO X para gaming.', 'Periféricos')")
                            db.execSQL("INSERT INTO products (name, price, image, description, category) VALUES ('Consola PS5', 699990.0, 'https://http2.mlstatic.com/D_NQ_NP_625848-MLA74102297437_012024-O.webp', 'La nueva generación de consolas de Sony.', 'Consolas')")
                            db.execSQL("INSERT INTO products (name, price, image, description, category) VALUES ('Mouse Gamer Razer Viper', 79990.0, 'https://http2.mlstatic.com/D_NQ_NP_908323-MLC52968316229_122022-O.webp', 'Experimenta una velocidad y precisión increíbles.', 'Periféricos')")
                            db.execSQL("INSERT INTO products (name, price, image, description, category) VALUES ('Monitor Gamer 27 144Hz', 299990.0, 'https://http2.mlstatic.com/D_NQ_NP_796599-MLC48805561108_012022-O.webp', 'Sumérgete en tus juegos con este monitor de 27 pulgadas.', 'Monitores')")
                            db.execSQL("INSERT INTO products (name, price, image, description, category) VALUES ('GTA 6 - Edición Estándar', 69990.0, 'https://media.vandal.net/i/1280x720/11-2023/20231181233342_1.jpg', 'La esperada nueva entrega de la saga Grand Theft Auto.', 'Juegos')")
                        }
                    }
                })
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
