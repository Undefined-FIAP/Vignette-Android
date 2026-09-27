package com.fiap.br.vignette.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.fiap.br.vignette.R
import com.fiap.br.vignette.components.SommelierFloatingActionButton
import com.fiap.br.vignette.components.VignetteBottomAppBar
import com.fiap.br.vignette.components.VignetteTopAppBar
import com.fiap.br.vignette.navigation.ScreenRoutes
import com.fiap.br.vignette.navigation.VignetteNavHost

@Composable
fun MainScreen(showToast: (message: String) -> Unit) {
    val navController = rememberNavController()
    val current by navController.currentBackStackEntryAsState()
    val isHome = current?.destination?.route == ScreenRoutes.Home.route
    val cartMessage = stringResource(R.string.toast_cart)
    val navigationMessage = stringResource(R.string.toast_navigation)
    val sommelierMessage = stringResource(R.string.toast_sommelier)

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            if (isHome) {
                VignetteTopAppBar(onCartClick = { showToast(cartMessage) })
            }
        },
        bottomBar = {
            if (isHome) {
                VignetteBottomAppBar(onItemClick = { showToast(navigationMessage) })
            }
        },
        floatingActionButton = {
            if (isHome) {
                SommelierFloatingActionButton(onClick = { showToast(sommelierMessage) })
            }
        }
    ) { padding ->
        VignetteNavHost(
            navController = navController,
            showToast = showToast,
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        )
    }
}
