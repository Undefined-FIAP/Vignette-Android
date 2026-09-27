package com.fiap.br.vignette.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fiap.br.vignette.R
import com.fiap.br.vignette.ui.theme.VignetteTheme

@Composable
fun VignettePrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 54.dp),
        shape = RoundedCornerShape(14.dp)
    ) {
        Text(text)
    }
}

@Preview(showBackground = true)
@Composable
private fun VignettePrimaryButtonPreview() {
    VignetteTheme {
        VignettePrimaryButton(text = stringResource(R.string.register_action), onClick = {})
    }
}
