package com.example.levelupgamer_.data

import android.content.Context
import com.example.levelupgamer_.network.NewsApiService
import com.example.levelupgamer_.remote.ApiService
import com.example.levelupgamer_.remote.RetrofitClient
import com.example.levelupgamer_.repository.NewsRepository
import com.example.levelupgamer_.repository.ProductoRepository
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit

interface AppContainer {
    val productoRepository: ProductoRepository
    val usuarioDao: UsuarioDao
    val newsRepository: NewsRepository
}

class AppDataContainer(private val context: Context) : AppContainer {

    private val apiService: ApiService by lazy {
        RetrofitClient.instance
    }

    // --- Volvemos a la configuración de NewsAPI.org ---
    private val newsApiBaseUrl = "https://newsapi.org/v2/"

    private val json = Json { ignoreUnknownKeys = true }

    private val newsApiRetrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(newsApiBaseUrl)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
    }

    private val newsApiService: NewsApiService by lazy {
        newsApiRetrofit.create(NewsApiService::class.java)
    }

    // --- Fin de la configuración ---

    override val usuarioDao: UsuarioDao by lazy {
        AppDatabase.getDatabase(context).usuarioDao()
    }

    override val productoRepository: ProductoRepository by lazy {
        ProductoRepository(
            productoDao = AppDatabase.getDatabase(context).productoDao(),
            apiService = apiService
        )
    }

    override val newsRepository: NewsRepository by lazy {
        NewsRepository(newsApiService = newsApiService)
    }
}
