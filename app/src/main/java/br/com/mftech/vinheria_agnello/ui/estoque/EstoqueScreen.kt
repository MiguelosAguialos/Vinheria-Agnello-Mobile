package br.com.mftech.vinheria_agnello.ui.estoque

import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import br.com.mftech.vinheria_agnello.R
import br.com.mftech.vinheria_agnello.components.AgnelloFab
import br.com.mftech.vinheria_agnello.components.AgnelloTopAppBar
import br.com.mftech.vinheria_agnello.data.CategoriaProduto
import br.com.mftech.vinheria_agnello.data.Produto
import br.com.mftech.vinheria_agnello.ui.theme.WineRed
import java.text.NumberFormat
import java.util.Locale

/** Listagem do estoque: cada produto com preço, quantidade, selo de esgotado e ações. */
@Composable
fun EstoqueScreen(
    onVoltar: () -> Unit,
    onNovo: () -> Unit,
    onEditar: (Long) -> Unit,
    viewModel: EstoqueViewModel = viewModel()
) {
    val produtos by viewModel.produtos.collectAsState()
    var produtoParaExcluir by remember { mutableStateOf<Produto?>(null) }

    Scaffold(
        topBar = {
            AgnelloTopAppBar(
                title = stringResource(R.string.estoque_titulo),
                showBackButton = true,
                onBackClick = onVoltar
            )
        },
        floatingActionButton = {
            AgnelloFab(
                icon = Icons.Filled.Add,
                contentDescription = stringResource(R.string.estoque_novo_produto),
                onClick = onNovo
            )
        }
    ) { innerPadding ->
        if (produtos.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    stringResource(R.string.estoque_vazio),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 88.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(produtos, key = { it.id }) { produto ->
                    ProdutoItem(
                        produto = produto,
                        onEditar = { onEditar(produto.id) },
                        onExcluir = { produtoParaExcluir = produto }
                    )
                }
            }
        }
    }

    produtoParaExcluir?.let { produto ->
        AlertDialog(
            onDismissRequest = { produtoParaExcluir = null },
            title = { Text(stringResource(R.string.estoque_excluir_titulo)) },
            text = { Text(stringResource(R.string.estoque_excluir_mensagem, produto.nome)) },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.excluir(produto)
                    produtoParaExcluir = null
                }) {
                    Text(
                        stringResource(R.string.estoque_excluir),
                        color = MaterialTheme.colorScheme.error,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { produtoParaExcluir = null }) {
                    Text(stringResource(R.string.estoque_cancelar))
                }
            }
        )
    }
}

@Composable
private fun ProdutoItem(
    produto: Produto,
    onEditar: () -> Unit,
    onExcluir: () -> Unit
) {
    val moeda = remember { NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR")) }
    val detalhes = if (produto.categoria == CategoriaProduto.VINHO) {
        listOfNotNull(produto.tipo, produto.regiao, produto.pais, produto.safra?.toString())
            .joinToString(" · ")
    } else {
        stringResource(R.string.categoria_acessorio)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    produto.nome,
                    modifier = Modifier.weight(1f),
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                if (produto.esgotado) {
                    Spacer(Modifier.width(8.dp))
                    Box(
                        modifier = Modifier
                            .background(
                                color = MaterialTheme.colorScheme.error.copy(alpha = 0.12f),
                                shape = RoundedCornerShape(5.dp)
                            )
                            .padding(horizontal = 6.dp, vertical = 3.dp)
                    ) {
                        Text(
                            stringResource(R.string.estoque_esgotado),
                            color = MaterialTheme.colorScheme.error,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(Modifier.height(2.dp))
            Text(
                detalhes,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        moeda.format(produto.preco),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = WineRed
                    )
                    Text(
                        stringResource(R.string.estoque_quantidade, produto.estoque),
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Row {
                    IconButton(onClick = onEditar) {
                        Icon(
                            Icons.Filled.Edit,
                            contentDescription = stringResource(R.string.estoque_editar),
                            tint = WineRed
                        )
                    }
                    IconButton(onClick = onExcluir) {
                        Icon(
                            Icons.Filled.Delete,
                            contentDescription = stringResource(R.string.estoque_excluir),
                            tint = MaterialTheme.colorScheme.error
                        )
                    }
                }
            }
        }
    }
}
