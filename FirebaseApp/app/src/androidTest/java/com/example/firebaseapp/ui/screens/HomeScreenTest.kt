package com.example.firebaseapp.ui.screens

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import junit.framework.TestCase.assertTrue
import org.junit.Rule
import org.junit.Test

/**
 * Tests de UI para la pantalla Home (HomeScreen).
 *
 * Utilizan createComposeRule para renderizar el composable de forma
 * aislada sin necesidad de lanzar la Activity completa. Se prueba
 * que HomeScreen muestre correctamente los datos del usuario
 * autenticado y que el botón de cerrar sesión funcione adecuadamente.
 */
class HomeScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    /**
     * Test: HomeScreen muestra correctamente el email del usuario.
     */
    @Test
    fun homeScreen_displays_user_email() {

        composeTestRule.setContent {
            MaterialTheme {
                HomeScreen(
                    userEmail = "test@test.com",
                    onLogout = {}
                )
            }
        }

        composeTestRule.waitForIdle()

        composeTestRule
            .onNodeWithText("test@test.com", substring = true)
            .assertExists()
    }

    /**
     * Test: HomeScreen muestra el botón de cerrar sesión.
     */
    @Test
    fun homeScreen_displays_logout_button() {

        composeTestRule.setContent {
            MaterialTheme {
                HomeScreen(
                    userEmail = "test@test.com",
                    onLogout = {}
                )
            }
        }

        composeTestRule.waitForIdle()

        composeTestRule
            .onNodeWithText("Cerrar Sesion")
            .assertExists()
    }

    /**
     * Test: El botón logout ejecuta el callback.
     */
    @Test
    fun logout_button_calls_callback() {

        var logoutClicked = false

        composeTestRule.setContent {
            MaterialTheme {
                HomeScreen(
                    userEmail = "test@test.com",
                    onLogout = {
                        logoutClicked = true
                    }
                )
            }
        }

        composeTestRule.waitForIdle()

        composeTestRule
            .onNodeWithText("Cerrar Sesion")
            .performClick()

        assertTrue(logoutClicked)
    }
}