package com.fiap.br.vignette.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalResources
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.fiap.br.vignette.R
import com.fiap.br.vignette.screens.HomeScreen
import com.fiap.br.vignette.screens.CommunityScreen
import com.fiap.br.vignette.screens.LoginScreen
import com.fiap.br.vignette.screens.OrderTrackingScreen
import com.fiap.br.vignette.screens.ProductDetailScreen
import com.fiap.br.vignette.screens.RegisterScreen

@Composable
fun VignetteNavHost(
    navController: NavHostController,
    showToast: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val resources = LocalResources.current

    NavHost(
        navController = navController,
        startDestination = ScreenRoutes.Login.route,
        modifier = modifier
    ) {
        composable(ScreenRoutes.Login.route) {
            LoginScreen(
                onLoginClick = { navController.navigate(ScreenRoutes.Home.route) },
                onCreateAccountClick = { navController.navigate(ScreenRoutes.Register.route) }
            )
        }
        composable(ScreenRoutes.Register.route) {
            RegisterScreen(
                onRegisterClick = {
                    navController.popBackStack(ScreenRoutes.Login.route, inclusive = false)
                },
                onBackToLoginClick = { navController.popBackStack() }
            )
        }
        composable(ScreenRoutes.Home.route) {
            HomeScreen(
                onNotice = { showToast(resources.getString(it)) },
                onProductClick = { navController.navigate(ScreenRoutes.ProductDetail.route) },
                onViewAllClick = { navController.navigate(ScreenRoutes.ProductDetail.route) }
            )
        }
        composable(ScreenRoutes.Community.route) {
            CommunityScreen(onReserve = { showToast(resources.getString(R.string.toast_reservations)) })
        }
        composable(ScreenRoutes.ProductDetail.route) {
            ProductDetailScreen(onAddToCellar = { showToast(resources.getString(R.string.toast_add_cellar)) })
        }
        composable(ScreenRoutes.OrderTracking.route) {
            OrderTrackingScreen(
                onBackClick = { navController.popBackStack() },
                onContactSupport = { showToast(resources.getString(R.string.toast_support)) }
            )
        }
    }
}
