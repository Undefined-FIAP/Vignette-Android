package com.fiap.br.vignette.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalResources
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.fiap.br.vignette.R
import com.fiap.br.vignette.data.Produto
import com.fiap.br.vignette.screens.HomeScreen
import com.fiap.br.vignette.screens.CommunityScreen
import com.fiap.br.vignette.screens.EstoqueScreen
import com.fiap.br.vignette.screens.LoginScreen
import com.fiap.br.vignette.screens.OrderTrackingScreen
import com.fiap.br.vignette.screens.ProductDetailScreen
import com.fiap.br.vignette.screens.ProdutoFormScreen
import com.fiap.br.vignette.screens.RegisterScreen
import com.fiap.br.vignette.viewmodel.EstoqueViewModel

@Composable
fun VignetteNavHost(
    navController: NavHostController,
    showToast: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val resources = LocalResources.current
    val estoqueViewModel: EstoqueViewModel = viewModel(factory = EstoqueViewModel.Factory)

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
        composable(ScreenRoutes.Stock.route) {
            val produtos by estoqueViewModel.produtos.collectAsStateWithLifecycle()
            val busca by estoqueViewModel.busca.collectAsStateWithLifecycle()
            EstoqueScreen(
                produtos = produtos,
                busca = busca,
                onBuscaChange = { estoqueViewModel.busca.value = it },
                onNovoClick = { navController.navigate(ScreenRoutes.ProductForm.create()) },
                onEditarClick = { navController.navigate(ScreenRoutes.ProductForm.create(it.id)) },
                onExcluir = { estoqueViewModel.excluir(it) }
            )
        }
        composable(
            ScreenRoutes.ProductForm.route,
            arguments = listOf(navArgument("id") { type = NavType.LongType; defaultValue = 0L })
        ) { entry ->
            val id = entry.arguments?.getLong("id") ?: 0L
            val produto by produceState<Produto?>(null, id) {
                value = if (id != 0L) estoqueViewModel.buscarPorId(id) else null
            }
            // espera carregar o produto antes de montar o formulario de edicao
            if (id == 0L || produto != null) {
                ProdutoFormScreen(
                    produto = produto,
                    onSalvar = {
                        estoqueViewModel.salvar(it)
                        navController.popBackStack()
                    },
                    onBackClick = { navController.popBackStack() }
                )
            }
        }
    }
}
