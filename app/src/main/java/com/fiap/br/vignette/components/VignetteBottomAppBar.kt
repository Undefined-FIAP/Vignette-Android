package com.fiap.br.vignette.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LocalShipping
import androidx.compose.material.icons.outlined.WineBar
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fiap.br.vignette.R
import com.fiap.br.vignette.navigation.ScreenRoutes
import com.fiap.br.vignette.ui.theme.VignetteTheme

@Composable
fun VignetteBottomAppBar(
    modifier: Modifier = Modifier,
    selectedRoute: String = ScreenRoutes.Home.route,
    onItemClick: (String) -> Unit = {}
) {
    BottomAppBar(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background,
        contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
        tonalElevation = 0.dp,
        contentPadding = PaddingValues(horizontal = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            BottomBarItem(
                stringResource(R.string.navigation_home),
                Icons.Outlined.Home,
                selectedRoute == ScreenRoutes.Home.route,
                { onItemClick(ScreenRoutes.Home.route) },
                Modifier.weight(1f)
            )
            BottomBarItem(
                stringResource(R.string.navigation_community),
                Icons.Outlined.Groups,
                selectedRoute == ScreenRoutes.Community.route,
                { onItemClick(ScreenRoutes.Community.route) },
                Modifier.weight(1f)
            )
            BottomBarItem(
                stringResource(R.string.navigation_orders),
                Icons.Outlined.LocalShipping,
                selectedRoute == ScreenRoutes.OrderTracking.route,
                { onItemClick(ScreenRoutes.OrderTracking.route) },
                Modifier.weight(1f)
            )
            BottomBarItem(
                stringResource(R.string.navigation_cellar),
                Icons.Outlined.WineBar,
                selectedRoute == ScreenRoutes.ProductDetail.route,
                { onItemClick(ScreenRoutes.ProductDetail.route) },
                Modifier.weight(1f)
            )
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
    val tint = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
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
                    .background(MaterialTheme.colorScheme.primaryContainer),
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

@Preview(showBackground = true)
@Composable
private fun VignetteBottomAppBarPreview() {
    VignetteTheme {
        VignetteBottomAppBar()
    }
}
