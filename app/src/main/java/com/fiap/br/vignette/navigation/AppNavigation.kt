package com.fiap.br.vignette.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.fiap.br.vignette.components.SommelierFloatingActionButton
import com.fiap.br.vignette.components.VignetteBottomAppBar
import com.fiap.br.vignette.components.VignetteTopAppBar
import com.fiap.br.vignette.screens.HomeScreen
import com.fiap.br.vignette.screens.LoginScreen
import com.fiap.br.vignette.screens.RegisterScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val showHomeChrome = backStackEntry?.destination?.route == ScreenRoutes.Home.route

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { if (showHomeChrome) VignetteTopAppBar() },
        bottomBar = { if (showHomeChrome) VignetteBottomAppBar() },
        floatingActionButton = { if (showHomeChrome) SommelierFloatingActionButton() }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = ScreenRoutes.Login.route,
            modifier = Modifier.fillMaxSize().padding(innerPadding)
        ) {
            composable(ScreenRoutes.Login.route) {
                LoginScreen(
                    onLoginClick = { navController.navigate(ScreenRoutes.Home.route) },
                    onCreateAccountClick = { navController.navigate(ScreenRoutes.Register.route) }
                )
            }
            composable(ScreenRoutes.Register.route) {
                RegisterScreen(
                    onRegisterClick = { navController.popBackStack(ScreenRoutes.Login.route, false) },
                    onBackToLoginClick = { navController.popBackStack() }
                )
            }
            composable(ScreenRoutes.Home.route) { HomeScreen() }
        }
    }
}
