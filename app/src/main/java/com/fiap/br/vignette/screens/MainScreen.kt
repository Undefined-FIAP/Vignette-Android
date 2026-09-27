package com.fiap.br.vignette.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material.icons.outlined.WineBar
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalResources
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.fiap.br.vignette.R
import com.fiap.br.vignette.navigation.ScreenRoutes
import com.fiap.br.vignette.ui.theme.VignettePrimary
import com.fiap.br.vignette.ui.theme.VignetteTheme
import androidx.compose.ui.res.stringResource

@Composable
fun MainScreen(
    showToast: (message: String) -> Unit
) {
    val nav = rememberNavController()
    val current by nav.currentBackStackEntryAsState()
    val isHome = current?.destination?.route == ScreenRoutes.Home.route
    val resources = LocalResources.current
    val cartMessage = stringResource(R.string.toast_cart)
    val navigationMessage = stringResource(R.string.toast_navigation)
    val sommelierMessage = stringResource(R.string.toast_sommelier)

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            if (isHome) {
                VignetteTopAppBar(onCartClick = { showToast(cartMessage) })
            }
        },
        bottomBar = { if (isHome) VignetteBottomAppBar(onItemClick = { showToast(navigationMessage) }) },
        floatingActionButton = {
            if (isHome) SommelierFloatingActionButton(onClick = {
                showToast(sommelierMessage)
            })
        }
    ) { padding ->
        NavHost(
            navController = nav,
            startDestination = ScreenRoutes.Login.route,
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            composable(ScreenRoutes.Login.route) {
                LoginScreen(
                    { nav.navigate(ScreenRoutes.Home.route) },
                    { nav.navigate(ScreenRoutes.Register.route) })
            }
            composable(ScreenRoutes.Register.route) {
                RegisterScreen({
                    nav.popBackStack(
                        ScreenRoutes.Login.route,
                        false
                    )
                }, { nav.popBackStack() })
            }
            composable(ScreenRoutes.Home.route) { HomeScreen(onNotice = { showToast(resources.getString(it)) }) }
        }
    }
}


private val MutedInk = Color(0xFF817779)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VignetteTopAppBar(modifier: Modifier = Modifier, onCartClick: () -> Unit = {}) {
    CenterAlignedTopAppBar(
        modifier = modifier,
        title = {
            Text(
                text = stringResource(R.string.app_name),
                color = VignettePrimary,
                style = MaterialTheme.typography.titleLarge.copy(fontSize = 27.sp)
            )
        },
        actions = {
            IconButton(
                onClick = onCartClick,
                colors = IconButtonDefaults.iconButtonColors(disabledContentColor = Color(0xFF302829))
            ) {
                BadgedBox(badge = { Badge(containerColor = Color(0xFF765C35)) }) {
                    Icon(Icons.Outlined.ShoppingCart, contentDescription = stringResource(R.string.cart_accessibility))
                }
            }
        }
    )
}

@Composable
private fun VignetteBottomAppBar(modifier: Modifier = Modifier, onItemClick: () -> Unit = {}) {
    BottomAppBar(
        modifier = modifier,
        containerColor = Color.White,
        contentColor = MutedInk,
        tonalElevation = 3.dp,
        contentPadding = PaddingValues(horizontal = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            BottomBarItem(stringResource(R.string.navigation_home), Icons.Outlined.Home, true, onItemClick, Modifier.weight(1f))
            BottomBarItem(
                stringResource(R.string.navigation_collections),
                Icons.Outlined.GridView,
                false,
                onItemClick,
                Modifier.weight(1f)
            )
            BottomBarItem(
                stringResource(R.string.navigation_community),
                Icons.Outlined.Groups,
                false,
                onItemClick,
                Modifier.weight(1f)
            )
            BottomBarItem(stringResource(R.string.navigation_cellar), Icons.Outlined.WineBar, false, onItemClick, Modifier.weight(1f))
        }
    }
}

@Composable
private fun BottomBarItem(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val tint = if (selected) VignettePrimary else MutedInk
    Column(
        modifier = modifier
            .height(64.dp)
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (selected) {
            Box(
                modifier = Modifier
                    .size(width = 54.dp, height = 29.dp)
                    .clip(RoundedCornerShape(50))
                    .background(Color(0xFFF2E6E8)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, modifier = Modifier.size(20.dp), tint = tint)
            }
        } else {
            Icon(icon, contentDescription = null, modifier = Modifier.size(20.dp), tint = tint)
        }
        Text(
            text = label,
            modifier = Modifier.padding(top = 3.dp),
            color = tint,
            style = MaterialTheme.typography.bodySmall.copy(fontSize = 9.sp, lineHeight = 12.sp),
            maxLines = 1
        )
    }
}

@Composable
fun SommelierFloatingActionButton(modifier: Modifier = Modifier, onClick: () -> Unit = {}) {
    FloatingActionButton(
        onClick = onClick,
        modifier = modifier,
        containerColor = VignettePrimary,
        contentColor = Color.White,
        shape = CircleShape
    ) {
        Icon(Icons.Outlined.ChatBubbleOutline, contentDescription = stringResource(R.string.sommelier_accessibility))
    }
}

@Preview(showBackground = true)
@Composable
private fun VignetteTopAppBarPreview() {
    VignetteTheme { VignetteTopAppBar() }
}

@Preview(showBackground = true)
@Composable
private fun VignetteBottomAppBarPreview() {
    VignetteTheme { VignetteBottomAppBar() }
}

@Preview(showBackground = true)
@Composable
private fun SommelierFloatingActionButtonPreview() {
    VignetteTheme {
        Box(Modifier.padding(16.dp)) { SommelierFloatingActionButton() }
    }
}
