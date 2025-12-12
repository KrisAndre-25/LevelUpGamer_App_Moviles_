package com.example.levelupgamer_.ui.screen

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.navigation.compose.rememberNavController
import com.example.levelupgamer_.model.Product
import com.example.levelupgamer_.viewmodel.CartViewModel
import com.example.levelupgamer_.viewmodel.CatalogoViewModel
import com.example.levelupgamer_.viewmodel.ProductsUiState
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.MutableStateFlow
import org.junit.Rule
import org.junit.Test

class CatalogoScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun catalogoScreen_muestraProductos() {
        val mockProducts = listOf(
            Product(id = 1, name = "Test Product 1", price = 10.0, image = "image1.jpg", description = "Description 1", category = "Category 1"),
            Product(id = 2, name = "Test Product 2", price = 20.0, image = "image2.jpg", description = "Description 2", category = "Category 2")
        )

        val mockCatalogoViewModel: CatalogoViewModel = mockk {
            every { products } returns MutableStateFlow(ProductsUiState.Success(mockProducts))
        }

        val mockCartViewModel: CartViewModel = mockk(relaxed = true)

        composeTestRule.setContent {
            CatalogoScreen(
                navController = rememberNavController(),
                cartViewModel = mockCartViewModel,
                catalogoViewModel = mockCatalogoViewModel
            )
        }

        composeTestRule.onNodeWithText("Test Product 1").assertIsDisplayed()
        composeTestRule.onNodeWithText("Test Product 2").assertIsDisplayed()
    }
}
