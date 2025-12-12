package com.example.levelupgamer_.model

import kotlinx.serialization.Serializable

// Modelo para la respuesta de la API de newsapi.org
@Serializable
data class NewsApiResponse(
    val articles: List<NewsArticle>
)

// Modelo para un solo artículo de newsapi.org
@Serializable
data class NewsArticle(
    val title: String? = null,
    val description: String? = null,
    val url: String? = null,
    val urlToImage: String? = null,
    val publishedAt: String? = null,
    val source: NewsSource? = null
)

// Modelo para la fuente de la noticia de newsapi.org
@Serializable
data class NewsSource(
    val name: String? = null
)
