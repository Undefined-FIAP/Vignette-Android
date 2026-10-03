package com.fiap.br.vignette.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
fun CommunityScreen(onReserve: () -> Unit, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp)) {
        Spacer(Modifier.height(32.dp))
        Text(stringResource(R.string.community_title), style = MaterialTheme.typography.titleLarge.copy(fontSize = 35.sp, lineHeight = 39.sp))
        Spacer(Modifier.height(12.dp))
        Text(stringResource(R.string.community_intro), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(38.dp))
        Text(stringResource(R.string.community_education_title), style = MaterialTheme.typography.titleMedium.copy(fontSize = 25.sp))
        Spacer(Modifier.height(16.dp))
        Article(R.drawable.community_serving, stringResource(R.string.community_masterclass_category), stringResource(R.string.community_masterclass_title), stringResource(R.string.community_masterclass_description))
        Article(R.drawable.community_glasses, stringResource(R.string.community_glasses_category), stringResource(R.string.community_glasses_title), null)
        Article(R.drawable.community_cellar, stringResource(R.string.community_cellar_category), stringResource(R.string.community_cellar_title), stringResource(R.string.community_cellar_description))
        Spacer(Modifier.height(26.dp))
        Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(MaterialTheme.colorScheme.surfaceVariant).padding(20.dp)) {
            Text(stringResource(R.string.community_events_title), style = MaterialTheme.typography.titleMedium.copy(fontSize = 25.sp))
            Spacer(Modifier.height(8.dp))
            Text(stringResource(R.string.community_events_description), style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(22.dp))
            Event(stringResource(R.string.community_event_one_date), stringResource(R.string.community_event_one_title), stringResource(R.string.community_event_one_location), onReserve)
            Event(stringResource(R.string.community_event_two_date), stringResource(R.string.community_event_two_title), stringResource(R.string.community_event_two_location), onReserve)
        }
        Spacer(Modifier.height(28.dp))
    }
}

@Composable
private fun Article(image: Int, category: String, title: String, description: String?) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Image(painterResource(image), contentDescription = title, modifier = Modifier.fillMaxWidth().height(180.dp), contentScale = ContentScale.Crop)
        Column(Modifier.padding(16.dp)) {
            Text(category, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold), color = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.height(6.dp))
            Text(title, style = MaterialTheme.typography.titleMedium.copy(fontSize = 20.sp, lineHeight = 25.sp))
            if (description != null) {
                Spacer(Modifier.height(6.dp))
                Text(description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun Event(date: String, title: String, location: String, onReserve: () -> Unit) {
    Column(Modifier.fillMaxWidth().padding(bottom = 24.dp)) {
        Text(date.uppercase(), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.height(6.dp))
        Text(title, style = MaterialTheme.typography.titleMedium.copy(fontSize = 20.sp, lineHeight = 25.sp))
        Spacer(Modifier.height(5.dp))
        Text(location, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(12.dp))
        Button(onClick = onReserve) { Text(stringResource(R.string.community_reserve_action)) }
    }
}
