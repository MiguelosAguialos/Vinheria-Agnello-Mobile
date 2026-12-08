package br.com.mftech.vinheria_agnello.ui.estoque

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import br.com.mftech.vinheria_agnello.R
import br.com.mftech.vinheria_agnello.components.AgnelloCategoryChips
import br.com.mftech.vinheria_agnello.components.AgnelloPrimaryButton
import br.com.mftech.vinheria_agnello.components.AgnelloTextField
import br.com.mftech.vinheria_agnello.components.AgnelloTopAppBar
import br.com.mftech.vinheria_agnello.data.CategoriaProduto
import br.com.mftech.vinheria_agnello.data.TIPOS_VINHO

/**
 * Cadastro e edição de produto. Com [produtoId] nulo cria um produto novo;
 * com um id, carrega o produto existente para edição.
 */
@Composable
fun ProdutoFormScreen(
    produtoId: Long?,
    onVoltar: () -> Unit,
    viewModel: EstoqueViewModel = viewModel()
) {
    var form by remember { mutableStateOf(ProdutoFormulario()) }
    var tentouSalvar by remember { mutableStateOf(false) }
    val erros = if (tentouSalvar) form.validar() else ErrosProduto()
    val ehVinho = form.categoria == CategoriaProduto.VINHO

    LaunchedEffect(produtoId) {
        if (produtoId != null) {
            viewModel.buscarPorId(produtoId)?.let { form = ProdutoFormulario.de(it) }
        }
    }

    Scaffold(
        topBar = {
            AgnelloTopAppBar(
                title = stringResource(
                    if (produtoId == null) R.string.produto_form_novo else R.string.produto_form_editar
                ),
                showBackButton = true,
                onBackClick = onVoltar
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
        ) {
            Spacer(Modifier.height(16.dp))

            Text(
                stringResource(R.string.produto_form_categoria),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(6.dp))
            AgnelloCategoryChips(
                categories = listOf(
                    stringResource(R.string.categoria_vinho),
                    stringResource(R.string.categoria_acessorio)
                ),
                selectedIndex = form.categoria.ordinal,
                onSelect = { form = form.copy(categoria = CategoriaProduto.entries[it]) }
            )

            Spacer(Modifier.height(16.dp))
            AgnelloTextField(
                value = form.nome,
                onValueChange = { form = form.copy(nome = it) },
                label = stringResource(R.string.produto_form_nome),
                errorMessage = erros.nome?.let { stringResource(it) }
            )

            if (ehVinho) {
                Spacer(Modifier.height(12.dp))
                Text(
                    stringResource(R.string.produto_form_tipo),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(6.dp))
                AgnelloCategoryChips(
                    categories = TIPOS_VINHO,
                    selectedIndex = TIPOS_VINHO.indexOf(form.tipo),
                    onSelect = { form = form.copy(tipo = TIPOS_VINHO[it]) }
                )
                erros.tipo?.let {
                    Text(
                        stringResource(it),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error,
                        fontWeight = FontWeight.Medium
                    )
                }

                Spacer(Modifier.height(12.dp))
                AgnelloTextField(
                    value = form.uva,
                    onValueChange = { form = form.copy(uva = it) },
                    label = stringResource(R.string.produto_form_uva),
                    errorMessage = erros.uva?.let { stringResource(it) }
                )
                Spacer(Modifier.height(12.dp))
                AgnelloTextField(
                    value = form.pais,
                    onValueChange = { form = form.copy(pais = it) },
                    label = stringResource(R.string.produto_form_pais),
                    errorMessage = erros.pais?.let { stringResource(it) }
                )
                Spacer(Modifier.height(12.dp))
                AgnelloTextField(
                    value = form.regiao,
                    onValueChange = { form = form.copy(regiao = it) },
                    label = stringResource(R.string.produto_form_regiao)
                )
                Spacer(Modifier.height(12.dp))
                AgnelloTextField(
                    value = form.safra,
                    onValueChange = { form = form.copy(safra = it) },
                    label = stringResource(R.string.produto_form_safra),
                    keyboardType = KeyboardType.Number,
                    errorMessage = erros.safra?.let { stringResource(it) }
                )
                Spacer(Modifier.height(12.dp))
                AgnelloTextField(
                    value = form.teorAlcoolico,
                    onValueChange = { form = form.copy(teorAlcoolico = it) },
                    label = stringResource(R.string.produto_form_teor),
                    keyboardType = KeyboardType.Decimal,
                    errorMessage = erros.teorAlcoolico?.let { stringResource(it) }
                )
            }

            Spacer(Modifier.height(12.dp))
            AgnelloTextField(
                value = form.volumeMl,
                onValueChange = { form = form.copy(volumeMl = it) },
                label = stringResource(R.string.produto_form_volume),
                keyboardType = KeyboardType.Number,
                errorMessage = erros.volumeMl?.let { stringResource(it) }
            )
            Spacer(Modifier.height(12.dp))
            AgnelloTextField(
                value = form.preco,
                onValueChange = { form = form.copy(preco = it) },
                label = stringResource(R.string.produto_form_preco),
                keyboardType = KeyboardType.Decimal,
                errorMessage = erros.preco?.let { stringResource(it) }
            )
            Spacer(Modifier.height(12.dp))
            AgnelloTextField(
                value = form.estoque,
                onValueChange = { form = form.copy(estoque = it) },
                label = stringResource(R.string.produto_form_estoque),
                keyboardType = KeyboardType.Number,
                errorMessage = erros.estoque?.let { stringResource(it) }
            )
            Spacer(Modifier.height(12.dp))
            AgnelloTextField(
                value = form.caracteristicas,
                onValueChange = { form = form.copy(caracteristicas = it) },
                label = stringResource(R.string.produto_form_caracteristicas)
            )
            Spacer(Modifier.height(12.dp))
            AgnelloTextField(
                value = form.descricao,
                onValueChange = { form = form.copy(descricao = it) },
                label = stringResource(R.string.produto_form_descricao),
                singleLine = false
            )

            Spacer(Modifier.height(24.dp))
            AgnelloPrimaryButton(
                text = stringResource(R.string.produto_form_salvar),
                onClick = {
                    tentouSalvar = true
                    if (!form.validar().temErro) {
                        viewModel.salvar(form.paraProduto())
                        onVoltar()
                    }
                }
            )
            Spacer(Modifier.height(32.dp))
        }
    }
}
