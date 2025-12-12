package com.example.levelupgamer_.viewmodel

import app.cash.turbine.test
import com.example.levelupgamer_.model.ApiProduct
import com.example.levelupgamer_.model.Rating
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@ExperimentalCoroutinesApi
class CartViewModelTest {

    // Usamos un dispatcher de prueba para controlar las corrutinas
    private val testDispatcher = StandardTestDispatcher()

    private lateinit var cartViewModel: CartViewModel

    // Antes de cada test, preparamos el entorno
    @Before
    fun setUp() {
        // Reemplazamos el Dispatcher.Main por nuestro dispatcher de prueba
        Dispatchers.setMain(testDispatcher)
        // Creamos una nueva instancia del ViewModel
        cartViewModel = CartViewModel()
    }

    // Después de cada test, limpiamos el entorno
    @After
    fun tearDown() {
        // Restauramos el Dispatcher.Main original
        Dispatchers.resetMain()
    }

    @Test
    fun `cuando se llama a checkout, el carrito se vacía y se muestra el mensaje de éxito`() = runTest {
        // 1. Arrange (Preparación)
        val product = ApiProduct(1, "Test Product", 100.0, "Desc", "Cat", "img", Rating(5.0, 10))
        cartViewModel.addToCart(product)

        // Asegurarnos de que el estado se actualice antes de proceder
        testDispatcher.scheduler.advanceUntilIdle()

        // 2. Act (Actuación)
        cartViewModel.checkout()

        // 3. Assert (Verificación)
        cartViewModel.uiState.test { 
            // Obtenemos el último estado emitido por el Flow
            val finalState = awaitItem()

            // Verificamos que la lista de productos esté vacía
            assertTrue("La lista de productos debería estar vacía", finalState.products.isEmpty())
            // Verificamos que el precio total sea cero
            assertEquals("El precio total debería ser 0.0", 0.0, finalState.totalPrice, 0.0)
            // Verificamos que el mensaje de éxito se deba mostrar
            assertTrue("El mensaje de éxito debería ser verdadero", finalState.showSuccessMessage)
        }
    }

    @Test
    fun `cuando se añade un producto, el estado del carrito se actualiza correctamente`() = runTest {
        // 1. Arrange
        val product = ApiProduct(1, "Test Product", 120.50, "Desc", "Cat", "img", Rating(5.0, 10))

        // 2. Act
        cartViewModel.addToCart(product)

        // 3. Assert
        cartViewModel.uiState.test {
            val updatedState = awaitItem()

            // Verificamos que hay un producto en el carrito
            assertEquals("Debería haber 1 producto en el carrito", 1, updatedState.products.size)
            // Verificamos que el producto en el carrito es el que añadimos
            assertEquals("El producto añadido debería ser 'Test Product'", "Test Product", updatedState.products[0].title)
            // Verificamos que el precio total es el correcto
            assertEquals("El precio total debería ser 120.50", 120.50, updatedState.totalPrice, 0.0)
        }
    }
}
