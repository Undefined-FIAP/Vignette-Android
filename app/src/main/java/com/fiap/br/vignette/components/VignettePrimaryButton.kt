package com.fiap.br.vignette.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.fiap.br.vignette.ui.theme.VignetteTheme

@Composable
fun VignettePrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(onClick = onClick, modifier = modifier.fillMaxWidth()) {
        Text(text)
    }
}

@Preview(showBackground = true)
@Composable
private fun VignettePrimaryButtonPreview() {
    VignetteTheme { VignettePrimaryButton(text = "Criar conta", onClick = {}) }
}
