package com.fiap.br.vignette

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.fiap.br.vignette.navigation.AppNavigation
import com.fiap.br.vignette.ui.theme.VignetteTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VignetteTheme {
                AppNavigation()
            }
        }
    }
}
