package com.example.levelupgamer_.remote

import com.example.levelupgamer_.model.RawgApiResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("games")
    suspend fun getGames(
        @Query("key") apiKey: String,
        @Query("page_size") pageSize: Int // Añadido para controlar el número de resultados
    ): RawgApiResponse
}
