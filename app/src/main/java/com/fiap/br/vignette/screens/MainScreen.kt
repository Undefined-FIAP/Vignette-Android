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
    val route = current?.destination?.route
    val isMainContent = route == ScreenRoutes.Home.route || route == ScreenRoutes.Community.route || route == ScreenRoutes.ProductDetail.route || route == ScreenRoutes.OrderTracking.route
    val sommelierMessage = stringResource(R.string.toast_sommelier)
    val cartMessage = stringResource(R.string.toast_cart)

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            if (isMainContent) {
                VignetteTopAppBar(
                    onCartClick = { showToast(cartMessage) },
                    onSignOutClick = {
                        navController.popBackStack(ScreenRoutes.Login.route, inclusive = false)
                    }
                )
            }
        },
        bottomBar = {
            if (isMainContent) {
                VignetteBottomAppBar(selectedRoute = route ?: ScreenRoutes.Home.route, onItemClick = { destination ->
                    if (route != destination) {
                        navController.navigate(destination) {
                            launchSingleTop = true
                            popUpTo(ScreenRoutes.Home.route)
                        }
                    }
                })
            }
        },
        floatingActionButton = {
            if (isMainContent) {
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
