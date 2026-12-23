package br.com.rafaseron.blankapp

import androidx.compose.ui.window.ComposeUIViewController
import br.com.rafaseron.blankapp.presentation.ui.SharedNavigation

fun MainViewController() = ComposeUIViewController {
    SharedNavigation()
}
