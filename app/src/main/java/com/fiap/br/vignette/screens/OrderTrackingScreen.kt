package com.fiap.br.vignette.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.LocalShipping
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.WineBar
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fiap.br.vignette.R

@Composable
fun OrderTrackingScreen(onBackClick: () -> Unit, onContactSupport: () -> Unit, modifier: Modifier = Modifier) {
    var deliveryInstructions by rememberSaveable { mutableStateOf("") }
    Column(modifier.fillMaxSize()) {
        Box(Modifier.fillMaxWidth().height(72.dp)) {
            IconButton(onClick = onBackClick, modifier = Modifier.align(Alignment.CenterStart).padding(start = 12.dp)) {
                Icon(Icons.AutoMirrored.Outlined.ArrowBack, contentDescription = stringResource(R.string.tracking_back), tint = MaterialTheme.colorScheme.primary)
            }
            Text(
                stringResource(R.string.tracking_title),
                modifier = Modifier.align(Alignment.Center),
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.titleLarge.copy(fontSize = 25.sp, lineHeight = 28.sp),
                textAlign = TextAlign.Center
            )
        }
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp)) {
        Spacer(Modifier.height(10.dp))
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.fillMaxWidth().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(stringResource(R.string.tracking_order_number), style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold))
                Spacer(Modifier.height(6.dp))
                Text(stringResource(R.string.tracking_eta_label), color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.titleMedium.copy(fontSize = 23.sp))
                Spacer(Modifier.height(5.dp))
                Text(stringResource(R.string.tracking_eta_date), style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold))
            }
        }
        Spacer(Modifier.height(28.dp))
        Stage(Icons.Outlined.WineBar, stringResource(R.string.tracking_stage_cellar_title), stringResource(R.string.tracking_stage_cellar_description), stringResource(R.string.tracking_status_completed), true)
        Stage(Icons.Outlined.Inventory2, stringResource(R.string.tracking_stage_packaging_title), stringResource(R.string.tracking_stage_packaging_description), stringResource(R.string.tracking_status_completed), true)
        Stage(Icons.Outlined.LocalShipping, stringResource(R.string.tracking_stage_shipping_title), stringResource(R.string.tracking_stage_shipping_description), stringResource(R.string.tracking_status_in_progress), true)
        Stage(Icons.Outlined.Check, stringResource(R.string.tracking_stage_delivery_title), stringResource(R.string.tracking_stage_delivery_description), stringResource(R.string.tracking_status_next), false)
        Spacer(Modifier.height(22.dp))
        Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(MaterialTheme.colorScheme.surfaceVariant).padding(16.dp)) {
            Text(stringResource(R.string.tracking_delivery_instructions), style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold))
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = deliveryInstructions,
                onValueChange = { deliveryInstructions = it },
                modifier = Modifier.fillMaxWidth().height(112.dp),
                placeholder = { Text(stringResource(R.string.tracking_delivery_hint)) }
            )
            Spacer(Modifier.height(18.dp))
            Button(onClick = onContactSupport, modifier = Modifier.fillMaxWidth().height(50.dp)) {
                Text(stringResource(R.string.tracking_contact_support))
            }
        }
        Spacer(Modifier.height(26.dp))
        }
    }
}

@Composable
private fun Stage(icon: ImageVector, title: String, description: String, status: String, active: Boolean) {
    val accent = if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = .45f)
    Row(Modifier.fillMaxWidth().padding(bottom = 24.dp), verticalAlignment = Alignment.Top) {
        Icon(icon, contentDescription = null, modifier = Modifier.size(40.dp).clip(RoundedCornerShape(10.dp)).background(accent).padding(10.dp), tint = MaterialTheme.colorScheme.onPrimary)
        Column(Modifier.padding(start = 18.dp)) {
            Text(title, color = accent, style = MaterialTheme.typography.titleMedium.copy(fontSize = 20.sp, lineHeight = 27.sp))
            Spacer(Modifier.height(4.dp))
            Text(description, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.height(6.dp))
            Text(status, color = accent, style = MaterialTheme.typography.bodySmall)
        }
    }
}
