package br.com.rafaseron.blankapp

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.CanvasBasedWindow
import br.com.rafaseron.blankapp.presentation.ui.SharedNavigation

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    CanvasBasedWindow(canvasElementId = "blank-app") {
        SharedNavigation()
    }
}
