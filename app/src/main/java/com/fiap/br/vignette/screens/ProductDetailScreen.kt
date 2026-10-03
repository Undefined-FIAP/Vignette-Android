package com.fiap.br.vignette.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fiap.br.vignette.R

@Composable
fun ProductDetailScreen(onAddToCellar: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState())
    ) {
        Image(
            painter = painterResource(R.drawable.detail_bottle),
            contentDescription = stringResource(R.string.detail_bottle_description),
            modifier = Modifier.fillMaxWidth().height(350.dp).padding(20.dp).clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Fit
        )
        Column(Modifier.padding(horizontal = 24.dp)) {
            Text(stringResource(R.string.detail_origin), color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.bodySmall)
            Spacer(Modifier.height(10.dp))
            Text(stringResource(R.string.detail_name), style = MaterialTheme.typography.titleLarge.copy(fontSize = 32.sp, lineHeight = 37.sp))
            Spacer(Modifier.height(8.dp))
            Text(stringResource(R.string.detail_price), color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.titleMedium.copy(fontSize = 22.sp))
            Spacer(Modifier.height(24.dp))
            Button(onClick = onAddToCellar, modifier = Modifier.fillMaxWidth().height(50.dp)) {
                Text(stringResource(R.string.detail_add_cellar))
            }
            Spacer(Modifier.height(26.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Fact(stringResource(R.string.detail_type_label), stringResource(R.string.detail_type_value), Modifier.weight(1f))
                Fact(stringResource(R.string.detail_grape_label), stringResource(R.string.detail_grape_value), Modifier.weight(1f))
            }
            Spacer(Modifier.height(14.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Fact(stringResource(R.string.detail_region_label), stringResource(R.string.detail_region_value), Modifier.weight(1f))
                Fact(stringResource(R.string.detail_alcohol_label), stringResource(R.string.detail_alcohol_value), Modifier.weight(1f))
            }
            Spacer(Modifier.height(24.dp))
            Text(stringResource(R.string.detail_tasting_title), style = MaterialTheme.typography.titleMedium.copy(fontSize = 23.sp))
            Spacer(Modifier.height(14.dp))
            TastingNote(stringResource(R.string.detail_aroma_label), stringResource(R.string.detail_aroma_description))
            TastingNote(stringResource(R.string.detail_flavor_label), stringResource(R.string.detail_flavor_description))
        }
        Spacer(Modifier.height(34.dp))
        Column(Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surfaceVariant).padding(24.dp)) {
            Text(stringResource(R.string.detail_pairings_title), style = MaterialTheme.typography.titleLarge.copy(fontSize = 29.sp))
            Spacer(Modifier.height(6.dp))
            Text(stringResource(R.string.detail_pairings_description), style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(22.dp))
            Pairing(R.drawable.pairing_cheese, stringResource(R.string.detail_pairing_cheese))
            Pairing(R.drawable.pairing_duck, stringResource(R.string.detail_pairing_duck))
            Pairing(R.drawable.pairing_cake, stringResource(R.string.detail_pairing_cake))
        }
    }
}

@Composable
private fun Fact(label: String, value: String, modifier: Modifier = Modifier) {
    Column(modifier) {
        Text(label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun TastingNote(label: String, value: String) {
    Column(Modifier.padding(bottom = 16.dp)) {
        Text(label, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold))
        Text(value, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun Pairing(image: Int, title: String) {
    Row(Modifier.fillMaxWidth().padding(bottom = 16.dp)) {
        Image(painterResource(image), contentDescription = title, modifier = Modifier.width(104.dp).height(90.dp).clip(RoundedCornerShape(10.dp)), contentScale = ContentScale.Crop)
        Text(title, modifier = Modifier.padding(start = 16.dp, top = 24.dp), style = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp))
    }
}
