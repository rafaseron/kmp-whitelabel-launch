package br.com.rafaseron.blankapp.presentation.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

@Composable
internal fun SharedNavigation() {
    var selected by remember { mutableStateOf(BlankScreen.Primeira) }

    MaterialTheme {
        Scaffold(
            bottomBar = {
                TabRow(selectedTabIndex = selected.ordinal) {
                    BlankScreen.entries.forEach { screen ->
                        Tab(
                            selected = screen == selected,
                            onClick = { selected = screen },
                            text = { Text(screen.title) },
                        )
                    }
                }
            },
        ) { padding ->
            ScreenContent(selected, Modifier.padding(padding))
        }
    }
}
