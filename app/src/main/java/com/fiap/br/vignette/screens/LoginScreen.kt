package com.fiap.br.vignette.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fiap.br.vignette.components.VignetteLogo
import com.fiap.br.vignette.components.VignettePrimaryButton
import com.fiap.br.vignette.components.VignetteTextField
import com.fiap.br.vignette.ui.theme.VignetteTheme

@Composable
fun LoginScreen(onCreateAccountClick: () -> Unit, modifier: Modifier = Modifier) {
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = modifier.fillMaxSize().padding(horizontal = 24.dp, vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        VignetteLogo()
        Spacer(Modifier.height(12.dp))
        Text("Entrar", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(32.dp))
        VignetteTextField(
            value = email,
            onValueChange = { email = it },
            label = "Email",
            modifier = Modifier.fillMaxWidth(),
            keyboardType = KeyboardType.Email
        )
        Spacer(Modifier.height(16.dp))
        VignetteTextField(
            value = password,
            onValueChange = { password = it },
            label = "Senha",
            modifier = Modifier.fillMaxWidth(),
            keyboardType = KeyboardType.Password,
            isPassword = true
        )
        Spacer(Modifier.height(24.dp))
        VignettePrimaryButton(text = "Criar conta", onClick = onCreateAccountClick)
    }
}

@Preview(showBackground = true)
@Composable
private fun LoginScreenPreview() {
    VignetteTheme { LoginScreen(onCreateAccountClick = {}) }
}
