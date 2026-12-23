package br.com.rafaseron.blankapp.presentation.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class BlankScreen(val title: String) {
    Primeira("Primeira Tela"),
    Segunda("Segunda Tela"),
    Terceira("Terceira Tela"),
}

@Composable
fun ScreenContent(screen: BlankScreen, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize()) {
        Box(modifier = Modifier.padding(start = 70.dp, top = 300.dp)) {
            Text(text = screen.title, fontSize = 40.sp)
        }
    }
}
