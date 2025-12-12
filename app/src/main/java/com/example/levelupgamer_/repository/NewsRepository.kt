package com.example.levelupgamer_.repository

import com.example.levelupgamer_.BuildConfig
import com.example.levelupgamer_.model.NewsArticle
import com.example.levelupgamer_.network.NewsApiService

class NewsRepository(private val newsApiService: NewsApiService) {

    // Volvemos a usar la clave de newsapi.org de forma segura
    private val apiKey = BuildConfig.NEWS_API_KEY

    /**
     * Obtiene las noticias de newsapi.org
     */
    suspend fun getNews(): List<NewsArticle> {
        val query = "videojuegos OR gaming OR PlayStation OR Xbox OR Nintendo"
        
        val response = newsApiService.getNews(
            query = query,
            language = "es",
            sortBy = "publishedAt",
            apiKey = apiKey
        )
        
        return response.articles
    }
}
