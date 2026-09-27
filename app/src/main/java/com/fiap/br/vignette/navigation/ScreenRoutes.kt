package com.fiap.br.vignette.navigation

sealed class ScreenRoutes(val route: String) {

    data object Login : ScreenRoutes("login")

    data object Register : ScreenRoutes("register")

    data object Home : ScreenRoutes("home")

}
