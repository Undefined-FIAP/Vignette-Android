package com.fiap.br.vignette.screens

import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextButton
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.res.stringResource
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fiap.br.vignette.R
import com.fiap.br.vignette.components.WineProductCard
import com.fiap.br.vignette.ui.theme.VignettePrimary
import com.fiap.br.vignette.ui.theme.VignetteTertiary
import com.fiap.br.vignette.ui.theme.VignetteTheme

private val Ink = Color(0xFF302829)
private val MutedInk = Color(0xFF817779)

fun interface NoticeHandler {
    operator fun invoke(@StringRes messageRes: Int)
}

@Composable
fun HomeScreen(modifier: Modifier = Modifier, onNotice: NoticeHandler = NoticeHandler {}) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        HeroSection()
        SearchBar(onNotice)
        FeaturedSection(onNotice)
        EditorialNote()
        Spacer(Modifier.height(72.dp))
    }
}

@Composable
private fun HeroSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .padding(top = 10.dp)
            .height(242.dp)
            .clip(RoundedCornerShape(22.dp))
    ) {
        Image(
            painter = painterResource(R.drawable.image_wine_discover),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = androidx.compose.ui.layout.ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        0f to Color(0xB52B2020),
                        .58f to Color(0x632B2020),
                        1f to Color.Transparent
                    )
                )
        )
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 22.dp, end = 92.dp, bottom = 22.dp)
        ) {
            Text(
                text = stringResource(R.string.home_hero_subtitle),
                color = Color(0xFFE8D8C6),
                style = MaterialTheme.typography.bodySmall,
                letterSpacing = 1.2.sp
            )
            Spacer(Modifier.height(7.dp))
            Text(
                text = stringResource(R.string.home_hero_title),
                color = Color.White,
                style = MaterialTheme.typography.titleLarge.copy(fontSize = 27.sp, lineHeight = 31.sp),
                maxLines = 2
            )
        }
    }
}

@Composable
private fun SearchBar(onNotice: NoticeHandler) {
    var query by rememberSaveable { mutableStateOf("") }
    OutlinedTextField(
        value = query,
        onValueChange = { query = it },
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(top = 16.dp),
        shape = RoundedCornerShape(16.dp),
        leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = stringResource(R.string.search_accessibility)) },
        placeholder = { Text(stringResource(R.string.search_hint)) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = { onNotice(R.string.toast_search) }),
        colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = Color(0xFFEDE7E1))
    )
}

@Composable
private fun FeaturedSection(onNotice: NoticeHandler) {
    Column(modifier = Modifier.padding(top = 26.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = stringResource(R.string.home_featured_title),
                color = Ink,
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            TextButton(onClick = { onNotice(R.string.toast_view_all) }) { Text(
                text = stringResource(R.string.home_view_all),
                color = VignettePrimary,
                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium)
            ) }
        }
        Row(
            modifier = Modifier
                .padding(top = 14.dp)
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            WineProductCard(
                name = stringResource(R.string.wine_luminaire_name),
                detail = stringResource(R.string.wine_luminaire_detail),
                price = stringResource(R.string.wine_luminaire_price),
                imageRes = R.drawable.image_wine_1,
                tags = listOf(stringResource(R.string.wine_tag_velvety), stringResource(R.string.wine_tag_oak)),
                onFavoriteClick = { onNotice(R.string.toast_favorite) },
                onAddClick = { onNotice(R.string.toast_add_cart) }
            )
            WineProductCard(
                name = stringResource(R.string.wine_reves_name),
                detail = stringResource(R.string.wine_reves_detail),
                price = stringResource(R.string.wine_reves_price),
                imageRes = R.drawable.image_wine_3,
                tags = listOf(stringResource(R.string.wine_tag_fruity), stringResource(R.string.wine_tag_elegant)),
                onFavoriteClick = { onNotice(R.string.toast_favorite) },
                onAddClick = { onNotice(R.string.toast_add_cart) }
            )
            WineProductCard(
                name = stringResource(R.string.wine_antico_name),
                detail = stringResource(R.string.wine_antico_detail),
                price = stringResource(R.string.wine_antico_price),
                imageRes = R.drawable.image_wine_2,
                tags = listOf(stringResource(R.string.wine_tag_fresh), stringResource(R.string.wine_tag_creamy)),
                onFavoriteClick = { onNotice(R.string.toast_favorite) },
                onAddClick = { onNotice(R.string.toast_add_cart) }
            )
        }
    }
}

@Composable
private fun EditorialNote() {
    Row(
        modifier = Modifier
            .padding(horizontal = 20.dp)
            .padding(top = 23.dp, bottom = 20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier
                .width(3.dp)
                .height(34.dp)
                .clip(RoundedCornerShape(50))
                .background(VignetteTertiary)
        )
        Spacer(Modifier.width(11.dp))
        Column {
            Text(
                stringResource(R.string.home_editorial_title),
                color = Ink,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium)
            )
            Text(
                stringResource(R.string.home_editorial_subtitle),
                color = MutedInk,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    VignetteTheme { HomeScreen() }
}
