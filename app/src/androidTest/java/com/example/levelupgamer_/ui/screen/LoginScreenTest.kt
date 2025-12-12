package com.example.levelupgamer_.ui.screen

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performTextInput
import androidx.navigation.compose.rememberNavController
import com.example.levelupgamer_.ui.theme.LevelUpGamer_Theme
import com.example.levelupgamer_.viewmodel.LoginUiState
import com.example.levelupgamer_.viewmodel.LoginViewModel
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.MutableStateFlow
import org.junit.Rule
import org.junit.Test

class LoginScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun loginScreen_componentesSeMuestranYRecibenInput() {
        val mockLoginViewModel: LoginViewModel = mockk(relaxed = true) {
            every { uiState } returns MutableStateFlow(LoginUiState())
        }

        composeTestRule.setContent {
            val navController = rememberNavController()
            LevelUpGamer_Theme {
                LoginScreen(navController = navController, loginViewModel = mockLoginViewModel)
            }
        }

        composeTestRule.onNodeWithTag("EmailField").assertIsDisplayed()
        composeTestRule.onNodeWithTag("PasswordField").assertIsDisplayed()
        composeTestRule.onNodeWithTag("LoginButton").assertIsDisplayed()

        composeTestRule.onNodeWithTag("EmailField").performTextInput("usuario@test.com")
        composeTestRule.onNodeWithTag("PasswordField").performTextInput("123456")
    }
}
