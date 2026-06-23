package com.example.diceroller

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.onNodeWithContentDescription
import com.example.diceroller.ui.theme.DiceRollerTheme
import org.junit.Rule
import org.junit.Test

class DiceUiTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun rollDice_initial_state_is_one() {
        composeTestRule.setContent {
            DiceRollerTheme {
                DiceRollerApp()
            }
        }
        // Mengecek apakah saat pertama buka, dadu angka 1 yang muncul
        composeTestRule.onNodeWithContentDescription("1").assertExists()
    }

    @Test
    fun button_click_works() {
        composeTestRule.setContent {
            DiceRollerTheme {
                DiceRollerApp()
            }
        }
        // Mencari tombol dengan teks "Roll" dan menekannya
        composeTestRule.onNodeWithText("Roll").performClick()
    }
}