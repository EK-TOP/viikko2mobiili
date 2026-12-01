package com.example.viikko2_tehtava

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performSemanticsAction
import androidx.compose.ui.test.performTextClearance
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.semantics.SemanticsActions
import org.junit.Rule
import org.junit.Test

class ElectricityTest {
    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()

    @Test
    fun calculatesBothVatRatesAndRejectsInvalidInput() {
        compose.onNodeWithText("Consumption in kWh").performTextInput("1000")
        compose.onNodeWithText("310.00 €").assertIsDisplayed()

        compose.onNodeWithContentDescription("VAT 10%").performClick()
        compose.onNodeWithText("275.00 €").assertIsDisplayed()

        compose.onNodeWithTag("priceSlider").performSemanticsAction(SemanticsActions.SetProgress) {
            it(0.5f)
        }
        compose.onNodeWithText("550.00 €").assertIsDisplayed()

        compose.onNodeWithText("Consumption in kWh").performTextClearance()
        compose.onNodeWithText("Consumption in kWh").performTextInput("-1")
        compose.onNodeWithText("Enter a non-negative number").assertIsDisplayed()
        compose.onNodeWithText("550.00 €").assertDoesNotExist()
    }
}
