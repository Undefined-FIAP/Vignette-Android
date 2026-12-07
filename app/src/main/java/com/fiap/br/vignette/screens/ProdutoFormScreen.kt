package com.fiap.br.vignette.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fiap.br.vignette.R
import com.fiap.br.vignette.components.VignettePrimaryButton
import com.fiap.br.vignette.components.VignetteTextField
import com.fiap.br.vignette.data.Produto
import com.fiap.br.vignette.data.categoriasProduto
import com.fiap.br.vignette.ui.theme.VignetteTheme

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProdutoFormScreen(
    produto: Produto?,
    onSalvar: (Produto) -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var nome by rememberSaveable { mutableStateOf(produto?.nome.orEmpty()) }
    var categoria by rememberSaveable { mutableStateOf(produto?.categoria ?: categoriasProduto.first()) }
    var uva by rememberSaveable { mutableStateOf(produto?.uva.orEmpty()) }
    var pais by rememberSaveable { mutableStateOf(produto?.pais.orEmpty()) }
    var safra by rememberSaveable { mutableStateOf(produto?.safra?.toString().orEmpty()) }
    var preco by rememberSaveable { mutableStateOf(produto?.preco?.toString().orEmpty()) }
    var quantidade by rememberSaveable { mutableStateOf(produto?.quantidadeEstoque?.toString().orEmpty()) }
    var descricao by rememberSaveable { mutableStateOf(produto?.descricao.orEmpty()) }
    var erro by rememberSaveable { mutableStateOf<Int?>(null) }

    Column(modifier.fillMaxSize()) {
        Box(Modifier.fillMaxWidth().height(72.dp)) {
            IconButton(onClick = onBackClick, modifier = Modifier.align(Alignment.CenterStart).padding(start = 12.dp)) {
                Icon(Icons.AutoMirrored.Outlined.ArrowBack, contentDescription = stringResource(R.string.tracking_back), tint = MaterialTheme.colorScheme.primary)
            }
            Text(
                stringResource(if (produto == null) R.string.product_form_new else R.string.product_form_edit),
                modifier = Modifier.align(Alignment.Center),
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.titleLarge.copy(fontSize = 25.sp, lineHeight = 28.sp),
                textAlign = TextAlign.Center
            )
        }
        Column(
            Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            VignetteTextField(nome, { nome = it }, stringResource(R.string.product_name), Modifier.fillMaxWidth())
            Text(stringResource(R.string.product_category), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                categoriasProduto.forEach { opcao ->
                    FilterChip(
                        selected = categoria == opcao,
                        onClick = { categoria = opcao },
                        label = { Text(opcao) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.primary
                        )
                    )
                }
            }
            VignetteTextField(uva, { uva = it }, stringResource(R.string.product_grape), Modifier.fillMaxWidth())
            VignetteTextField(pais, { pais = it }, stringResource(R.string.product_country), Modifier.fillMaxWidth())
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                VignetteTextField(safra, { safra = it }, stringResource(R.string.product_vintage), Modifier.weight(1f), KeyboardType.Number)
                VignetteTextField(quantidade, { quantidade = it }, stringResource(R.string.product_quantity), Modifier.weight(1f), KeyboardType.Number)
            }
            VignetteTextField(preco, { preco = it }, stringResource(R.string.product_price), Modifier.fillMaxWidth(), KeyboardType.Decimal)
            VignetteTextField(descricao, { descricao = it }, stringResource(R.string.product_description), Modifier.fillMaxWidth())
            erro?.let {
                Text(stringResource(it), color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            }
            Spacer(Modifier.height(4.dp))
            VignettePrimaryButton(
                text = stringResource(R.string.product_save),
                onClick = {
                    val precoValor = preco.replace(',', '.').toDoubleOrNull()
                    val quantidadeValor = quantidade.toIntOrNull()
                    erro = when {
                        nome.isBlank() -> R.string.product_error_name
                        precoValor == null || precoValor < 0 -> R.string.product_error_price
                        quantidadeValor == null || quantidadeValor < 0 -> R.string.product_error_quantity
                        safra.isNotBlank() && safra.toIntOrNull() == null -> R.string.product_error_vintage
                        else -> null
                    }
                    if (erro == null) {
                        onSalvar(
                            Produto(
                                id = produto?.id ?: 0,
                                nome = nome.trim(),
                                categoria = categoria,
                                uva = uva.trim(),
                                pais = pais.trim(),
                                safra = safra.toIntOrNull(),
                                preco = precoValor!!,
                                quantidadeEstoque = quantidadeValor!!,
                                descricao = descricao.trim()
                            )
                        )
                    }
                }
            )
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ProdutoFormScreenPreview() {
    VignetteTheme {
        ProdutoFormScreen(produto = null, onSalvar = {}, onBackClick = {})
    }
}
