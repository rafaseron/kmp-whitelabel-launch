package br.com.rafaseron.blankapp

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import br.com.rafaseron.blankapp.presentation.activities.MainActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class NavigationTest {
    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()

    @Test
    fun bottomBarNavigatesThroughAllScreensAndReturnsToFirst() {
        assertScreen("Primeira Tela")

        for (title in listOf("Segunda Tela", "Terceira Tela", "Primeira Tela")) {
            tab(title).performClick()
            assertScreen(title)
        }
    }

    private fun tab(title: String) = compose.onNode(hasText(title) and hasClickAction())

    private fun assertScreen(title: String) {
        tab(title).assertIsSelected()
        compose.onNode(hasText(title) and !hasClickAction()).assertIsDisplayed()
    }
}
