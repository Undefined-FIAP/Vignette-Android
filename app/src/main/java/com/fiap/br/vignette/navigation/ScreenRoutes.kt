package com.fiap.br.vignette.navigation

sealed class ScreenRoutes {

    data object Login : ScreenRoutes()

    data object Register : ScreenRoutes()

    data object Home : ScreenRoutes()

}