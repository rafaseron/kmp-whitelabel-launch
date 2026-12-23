package br.com.rafaseron.blankapp.presentation.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import br.com.rafaseron.blankapp.presentation.viewmodels.TerceiraUiState

@Preview(showBackground = true)
@Composable
private fun TerceiraScreenPreview() {
    TerceiraScreen(uiState = TerceiraUiState())
}
