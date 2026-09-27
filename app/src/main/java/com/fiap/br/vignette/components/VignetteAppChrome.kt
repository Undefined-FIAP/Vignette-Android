package com.fiap.br.vignette.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.background
import androidx.compose.ui.draw.clip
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fiap.br.vignette.ui.theme.VignettePrimary
import com.fiap.br.vignette.ui.theme.VignetteTheme

private val MutedInk = Color(0xFF817779)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VignetteTopAppBar(modifier: Modifier = Modifier) {
    CenterAlignedTopAppBar(
        modifier = modifier,
        title = {
            Text(
                text = "Vignette",
                color = VignettePrimary,
                style = MaterialTheme.typography.titleLarge.copy(fontSize = 27.sp)
            )
        },
        actions = {
            IconButton(
                onClick = {},
                enabled = false,
                colors = IconButtonDefaults.iconButtonColors(disabledContentColor = Color(0xFF302829))
            ) {
                BadgedBox(badge = { Badge(containerColor = Color(0xFF765C35)) }) {
                    Icon(Icons.Outlined.ShoppingCart, contentDescription = "Carrinho")
                }
            }
        }
    )
}

@Composable
fun VignetteBottomAppBar(modifier: Modifier = Modifier) {
    BottomAppBar(
        modifier = modifier,
        containerColor = Color.White,
        contentColor = MutedInk,
        tonalElevation = 3.dp,
        contentPadding = PaddingValues(horizontal = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().height(64.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            BottomBarItem("Início", Icons.Outlined.Home, selected = true, Modifier.weight(1f))
            BottomBarItem("Coleções", Icons.Outlined.GridView, selected = false, Modifier.weight(1f))
            BottomBarItem("Comunidade", Icons.Outlined.Groups, selected = false, Modifier.weight(1f))
            BottomBarItem("Adega", Icons.Outlined.WineBar, selected = false, Modifier.weight(1f))
        }
    }
}

@Composable
private fun BottomBarItem(label: String, icon: ImageVector, selected: Boolean, modifier: Modifier = Modifier) {
    val tint = if (selected) VignettePrimary else MutedInk
    Column(
        modifier = modifier.height(64.dp),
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
fun SommelierFloatingActionButton(modifier: Modifier = Modifier) {
    FloatingActionButton(
        onClick = {},
        modifier = modifier,
        containerColor = VignettePrimary,
        contentColor = Color.White,
        shape = CircleShape
    ) {
        Icon(Icons.Outlined.ChatBubbleOutline, contentDescription = "Perguntar ao sommelier")
    }
}

@OptIn(ExperimentalMaterial3Api::class)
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
