package com.fiap.br.vignette.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fiap.br.vignette.R
import com.fiap.br.vignette.data.Produto
import com.fiap.br.vignette.data.produtosExemplo
import com.fiap.br.vignette.ui.theme.VignetteTheme
import java.text.NumberFormat
import java.util.Locale

private val formatoPreco = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"))

@Composable
fun EstoqueScreen(
    produtos: List<Produto>,
    busca: String,
    onBuscaChange: (String) -> Unit,
    onNovoClick: () -> Unit,
    onEditarClick: (Produto) -> Unit,
    onExcluir: (Produto) -> Unit,
    modifier: Modifier = Modifier
) {
    var produtoParaExcluir by remember { mutableStateOf<Produto?>(null) }

    Box(modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize()) {
            Text(
                text = stringResource(R.string.stock_title),
                modifier = Modifier.padding(horizontal = 20.dp).padding(top = 12.dp),
                color = MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 22.sp)
            )
            Text(
                text = stringResource(R.string.stock_count, produtos.size, produtos.sumOf { it.quantidadeEstoque }),
                modifier = Modifier.padding(horizontal = 20.dp),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodySmall
            )
            OutlinedTextField(
                value = busca,
                onValueChange = onBuscaChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(top = 12.dp),
                shape = RoundedCornerShape(16.dp),
                leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
                placeholder = { Text(stringResource(R.string.stock_search_hint)) },
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant)
            )
            if (produtos.isEmpty()) {
                Text(
                    text = stringResource(R.string.stock_empty),
                    modifier = Modifier.padding(20.dp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            LazyColumn(
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 88.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(produtos, key = { it.id }) { produto ->
                    ProdutoCard(
                        produto = produto,
                        onEditarClick = { onEditarClick(produto) },
                        onExcluirClick = { produtoParaExcluir = produto }
                    )
                }
            }
        }
        FloatingActionButton(
            onClick = onNovoClick,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp),
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            shape = CircleShape
        ) {
            Icon(Icons.Outlined.Add, contentDescription = stringResource(R.string.stock_add))
        }
    }

    produtoParaExcluir?.let { produto ->
        AlertDialog(
            onDismissRequest = { produtoParaExcluir = null },
            title = { Text(stringResource(R.string.stock_delete_title)) },
            text = { Text(stringResource(R.string.stock_delete_message, produto.nome)) },
            confirmButton = {
                TextButton(onClick = {
                    onExcluir(produto)
                    produtoParaExcluir = null
                }) {
                    Text(stringResource(R.string.stock_delete_confirm), color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { produtoParaExcluir = null }) {
                    Text(stringResource(R.string.stock_cancel))
                }
            }
        )
    }
}

@Composable
private fun ProdutoCard(produto: Produto, onEditarClick: () -> Unit, onExcluirClick: () -> Unit) {
    Card(
        onClick = onEditarClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(Modifier.padding(start = 16.dp, top = 12.dp, bottom = 12.dp, end = 4.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(
                    text = produto.categoria.uppercase(),
                    color = MaterialTheme.colorScheme.tertiary,
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Medium),
                    letterSpacing = 1.sp
                )
                Text(
                    text = produto.nome,
                    color = MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = listOfNotNull(produto.uva, produto.pais, produto.safra?.toString()).joinToString(" · "),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(6.dp))
                Row {
                    Text(
                        text = formatoPreco.format(produto.preco),
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium)
                    )
                    Text(
                        text = stringResource(R.string.stock_quantity, produto.quantidadeEstoque),
                        modifier = Modifier.padding(start = 12.dp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
            IconButton(onClick = onEditarClick) {
                Icon(Icons.Outlined.Edit, contentDescription = stringResource(R.string.stock_edit), tint = MaterialTheme.colorScheme.primary)
            }
            IconButton(onClick = onExcluirClick) {
                Icon(Icons.Outlined.Delete, contentDescription = stringResource(R.string.stock_delete), tint = MaterialTheme.colorScheme.error)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun EstoqueScreenPreview() {
    VignetteTheme {
        EstoqueScreen(
            produtos = produtosExemplo.mapIndexed { i, p -> p.copy(id = i + 1L) },
            busca = "",
            onBuscaChange = {},
            onNovoClick = {},
            onEditarClick = {},
            onExcluir = {}
        )
    }
}
