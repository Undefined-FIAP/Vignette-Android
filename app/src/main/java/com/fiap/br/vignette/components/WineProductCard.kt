package com.fiap.br.vignette.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.IconButton
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fiap.br.vignette.R
import com.fiap.br.vignette.ui.theme.VignettePrimary
import com.fiap.br.vignette.ui.theme.VignetteSecondary
import com.fiap.br.vignette.ui.theme.VignetteSurfaceVariant
import com.fiap.br.vignette.ui.theme.VignetteTheme

private val Ink = Color(0xFF302829)
private val MutedInk = Color(0xFF817779)

@Composable
fun WineProductCard(
    name: String,
    detail: String,
    price: String,
    @DrawableRes imageRes: Int,
    tags: List<String>,
    modifier: Modifier = Modifier,
    onFavoriteClick: () -> Unit = {},
    onAddClick: () -> Unit = {}
) {
    Card(
        modifier = modifier.width(222.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(126.dp)
                    .clip(RoundedCornerShape(13.dp)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(imageRes),
                    contentDescription = stringResource(R.string.wine_bottle_accessibility, name),
                    modifier = Modifier.fillMaxWidth().height(126.dp),
                    contentScale = androidx.compose.ui.layout.ContentScale.Fit
                )
                Surface(
                    modifier = Modifier.align(Alignment.TopEnd).padding(8.dp).size(30.dp),
                    shape = CircleShape,
                    color = Color.White.copy(alpha = .86f)
                ) {
                    IconButton(onClick = onFavoriteClick) {
                        Icon(
                            imageVector = Icons.Outlined.FavoriteBorder,
                            contentDescription = stringResource(R.string.wine_favorite_accessibility, name),
                            modifier = Modifier.size(18.dp),
                            tint = VignettePrimary
                        )
                    }
                }
            }
            Row(
                modifier = Modifier.padding(top = 11.dp),
                horizontalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                tags.forEach { tag ->
                    Surface(color = VignetteSurfaceVariant, shape = RoundedCornerShape(50)) {
                        Text(
                            tag,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 4.dp),
                            color = VignetteSecondary,
                            style = MaterialTheme.typography.bodySmall.copy(fontSize = 9.sp, lineHeight = 12.sp)
                        )
                    }
                }
            }
            Text(
                text = name,
                modifier = Modifier.padding(top = 8.dp),
                color = Ink,
                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold, fontSize = 14.sp),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = detail,
                modifier = Modifier.padding(top = 3.dp),
                color = MutedInk,
                style = MaterialTheme.typography.bodySmall.copy(fontSize = 10.sp),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = price,
                modifier = Modifier.padding(top = 9.dp),
                color = VignettePrimary,
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp)
            )
            Button(
                onClick = onAddClick,
                modifier = Modifier.fillMaxWidth().padding(top = 9.dp).height(48.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = VignettePrimary,
                    contentColor = Color.White,
                    disabledContainerColor = VignettePrimary,
                    disabledContentColor = Color.White
                )
            ) {
                Text(
                    text = stringResource(R.string.wine_add_to_cart),
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                    maxLines = 1
                )
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFCFAF7)
@Composable
private fun WineProductCardPreview() {
    VignetteTheme {
        WineProductCard(
            name = stringResource(R.string.wine_luminaire_name),
            detail = stringResource(R.string.wine_luminaire_detail),
            price = stringResource(R.string.wine_luminaire_price),
            imageRes = R.drawable.image_wine_1,
            tags = listOf(stringResource(R.string.wine_tag_velvety), stringResource(R.string.wine_tag_oak)),
            modifier = Modifier.padding(16.dp)
        )
    }
}
