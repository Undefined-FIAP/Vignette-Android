package com.fiap.br.vignette.screens

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.MailOutline
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fiap.br.vignette.R
import com.fiap.br.vignette.components.AuthScreenLayout
import com.fiap.br.vignette.components.VignettePrimaryButton
import com.fiap.br.vignette.components.VignetteTextField
import com.fiap.br.vignette.ui.theme.VignetteTheme

@Composable
fun RegisterScreen(
    onRegisterClick: () -> Unit,
    onBackToLoginClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var name by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }

    AuthScreenLayout(
        title = stringResource(R.string.register_title),
        description = stringResource(R.string.register_description),
        headerDescription = stringResource(R.string.register_hero_title),
        modifier = modifier
    ) {
        VignetteTextField(
            value = name,
            onValueChange = { name = it },
            label = stringResource(R.string.auth_name),
            modifier = Modifier.fillMaxWidth(),
            keyboardType = KeyboardType.Text,
            isPassword = false,
            leadingIcon = Icons.Outlined.PersonOutline
        )
        Spacer(Modifier.height(14.dp))
        VignetteTextField(
            value = email,
            onValueChange = { email = it },
            label = stringResource(R.string.auth_email),
            modifier = Modifier.fillMaxWidth(),
            keyboardType = KeyboardType.Email,
            isPassword = false,
            leadingIcon = Icons.Outlined.MailOutline
        )
        Spacer(Modifier.height(14.dp))
        VignetteTextField(
            value = password,
            onValueChange = { password = it },
            label = stringResource(R.string.auth_password),
            modifier = Modifier.fillMaxWidth(),
            keyboardType = KeyboardType.Password,
            isPassword = true,
            leadingIcon = Icons.Outlined.Lock
        )
        Spacer(Modifier.height(24.dp))
        VignettePrimaryButton(
            text = stringResource(R.string.register_action),
            onClick = onRegisterClick
        )
        HorizontalDivider(
            modifier = Modifier.padding(vertical = 24.dp),
            color = MaterialTheme.colorScheme.outlineVariant
        )
        Text(
            text = stringResource(R.string.register_member),
            modifier = Modifier.fillMaxWidth(),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
        TextButton(onClick = onBackToLoginClick, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.register_back_to_login))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun RegisterScreenPreview() {
    VignetteTheme {
        RegisterScreen(onRegisterClick = {}, onBackToLoginClick = {})
    }
}

@Preview(showBackground = true)
@Composable
private fun RegisterScreenDarkPreview() {
    VignetteTheme(darkTheme = true) {
        RegisterScreen(onRegisterClick = {}, onBackToLoginClick = {})
    }
}
