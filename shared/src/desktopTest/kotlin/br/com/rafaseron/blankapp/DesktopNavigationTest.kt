package br.com.rafaseron.blankapp

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.runComposeUiTest
import br.com.rafaseron.blankapp.presentation.ui.BlankScreen
import br.com.rafaseron.blankapp.presentation.ui.SharedNavigation
import kotlin.test.Test

@OptIn(ExperimentalTestApi::class)
class DesktopNavigationTest {
    @Test
    fun switchesBetweenAllThreeScreens() = runComposeUiTest {
        setContent {
            SharedNavigation()
        }

        fun assertScreen(screen: BlankScreen) {
            onNode(hasText(screen.title) and !hasClickAction()).assertIsDisplayed()
        }

        assertScreen(BlankScreen.Primeira)
        for (screen in listOf(BlankScreen.Segunda, BlankScreen.Terceira, BlankScreen.Primeira)) {
            onNode(hasText(screen.title) and hasClickAction()).performClick()
            assertScreen(screen)
        }
    }
}
