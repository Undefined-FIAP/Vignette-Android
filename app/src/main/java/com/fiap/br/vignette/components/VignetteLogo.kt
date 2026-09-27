package com.fiap.br.vignette.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.fiap.br.vignette.ui.theme.VignetteTheme

@Composable
fun VignetteLogo(modifier: Modifier = Modifier) {
    Text(
        text = "Vignette",
        modifier = modifier,
        style = MaterialTheme.typography.titleLarge,
        color = MaterialTheme.colorScheme.primary,
        textAlign = TextAlign.Center
    )
}

@Preview(showBackground = true)
@Composable
private fun VignetteLogoPreview() {
    VignetteTheme { VignetteLogo() }
}
