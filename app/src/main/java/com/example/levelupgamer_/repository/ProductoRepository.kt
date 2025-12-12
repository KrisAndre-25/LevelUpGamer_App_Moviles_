package com.example.levelupgamer_.repository

import com.example.levelupgamer_.BuildConfig
import com.example.levelupgamer_.data.ProductoDao
import com.example.levelupgamer_.model.Game
import com.example.levelupgamer_.model.Product
import com.example.levelupgamer_.remote.ApiService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map

class ProductoRepository(
    private val productoDao: ProductoDao,
    private val apiService: ApiService
) {

    private val apiProductos: Flow<List<Product>> = flow {
        val games = getApiGames()
        val productList = games
            .filter { !it.backgroundImage.isNullOrEmpty() }
            .map { game ->
                Product(
                    id = game.id,
                    name = game.name,
                    price = game.rating * 10000, // Precio ficticio realista
                    image = game.backgroundImage ?: "",
                    description = "Rating: ${game.rating}",
                    category = game.platforms?.firstOrNull()?.platform?.name ?: "Multiplatform"
                )
            }
        emit(productList)
    }

    private val localProductos: Flow<List<Product>> = productoDao.getAllProducts()

    val hybridProducts: Flow<List<Product>> = apiProductos.combine(localProductos) { apiList, localList ->
        val productMap = apiList.associateBy { it.id }.toMutableMap()
        localList.forEach { localProduct ->
            productMap[localProduct.id] = localProduct
        }
        productMap.values.sortedBy { it.name }
    }

    fun getProductById(id: Int): Flow<Product?> {
        return hybridProducts.map { products ->
            products.find { it.id == id }
        }
    }

    suspend fun saveOrUpdateProduct(product: Product) {
        productoDao.upsertProduct(product)
    }

    suspend fun deleteProduct(productId: Int) {
        productoDao.deleteProduct(productId)
    }

    // --- MANEJO DE ERRORES ROBUSTO AÑADIDO AQUÍ ---
    private suspend fun getApiGames(): List<Game> {
        return try {
            val response = apiService.getGames(apiKey = BuildConfig.RAWG_API_KEY, pageSize = 100)
            response.results
        } catch (e: Exception) {
            // Si ocurre cualquier error de red (timeout, sin conexión, etc.),
            // devolvemos una lista vacía en lugar de lanzar una excepción.
            // La UI mostrará entonces los productos guardados localmente.
            emptyList()
        }
    }
}
