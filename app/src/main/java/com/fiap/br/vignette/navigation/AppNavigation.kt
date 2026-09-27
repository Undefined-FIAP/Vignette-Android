package com.fiap.br.vignette.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.fiap.br.vignette.screens.HomeScreen
import com.fiap.br.vignette.screens.LoginScreen
import com.fiap.br.vignette.screens.RegisterScreen
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = ScreenRoutes.Login) {
        composable<ScreenRoutes.Login> {
            LoginScreen(onCreateAccountClick = { navController.navigate(ScreenRoutes.Register) })
        }
        composable<ScreenRoutes.Register> {
            RegisterScreen(
                onRegisterClick = { navController.popBackStack(ScreenRoutes.Login, false) },
                onBackToLoginClick = { navController.popBackStack() }
            )
        }
        composable<ScreenRoutes.Home> { HomeScreen() }
    }
}
