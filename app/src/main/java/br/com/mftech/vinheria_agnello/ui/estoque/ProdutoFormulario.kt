package br.com.mftech.vinheria_agnello.ui.estoque

import androidx.annotation.StringRes
import br.com.mftech.vinheria_agnello.R
import br.com.mftech.vinheria_agnello.data.CategoriaProduto
import br.com.mftech.vinheria_agnello.data.Produto

/** Erros de validação, um por campo (null = campo válido). Valores são ids de string. */
data class ErrosProduto(
    @StringRes val nome: Int? = null,
    @StringRes val tipo: Int? = null,
    @StringRes val uva: Int? = null,
    @StringRes val pais: Int? = null,
    @StringRes val safra: Int? = null,
    @StringRes val teorAlcoolico: Int? = null,
    @StringRes val volumeMl: Int? = null,
    @StringRes val preco: Int? = null,
    @StringRes val estoque: Int? = null
) {
    val temErro: Boolean
        get() = listOf(nome, tipo, uva, pais, safra, teorAlcoolico, volumeMl, preco, estoque)
            .any { it != null }
}

/**
 * Campos do formulário como texto digitado. As regras repetem as constraints da
 * TB_Vinho (preço >= 0, estoque >= 0, teor 0–25, volume > 0, safra 1900–2100).
 */
data class ProdutoFormulario(
    val id: Long = 0,
    val categoria: CategoriaProduto = CategoriaProduto.VINHO,
    val nome: String = "",
    val tipo: String = "",
    val uva: String = "",
    val pais: String = "",
    val regiao: String = "",
    val safra: String = "",
    val teorAlcoolico: String = "",
    val volumeMl: String = "",
    val preco: String = "",
    val estoque: String = "",
    val caracteristicas: String = "",
    val descricao: String = "",
    val imagemUrl: String = ""
) {
    private val ehVinho get() = categoria == CategoriaProduto.VINHO

    fun validar(): ErrosProduto {
        val precoNum = preco.paraDouble()
        val estoqueNum = estoque.trim().toIntOrNull()
        val safraNum = safra.trim().toIntOrNull()
        val teorNum = teorAlcoolico.paraDouble()
        val volumeNum = volumeMl.trim().toIntOrNull()

        return ErrosProduto(
            nome = if (nome.isBlank()) R.string.erro_obrigatorio else null,
            preco = when {
                precoNum == null -> R.string.erro_obrigatorio
                precoNum < 0 -> R.string.erro_preco
                else -> null
            },
            estoque = when {
                estoqueNum == null -> R.string.erro_obrigatorio
                estoqueNum < 0 -> R.string.erro_estoque
                else -> null
            },
            tipo = if (ehVinho && tipo.isBlank()) R.string.erro_obrigatorio else null,
            uva = if (ehVinho && uva.isBlank()) R.string.erro_obrigatorio else null,
            pais = if (ehVinho && pais.isBlank()) R.string.erro_obrigatorio else null,
            teorAlcoolico = when {
                ehVinho && teorNum == null -> R.string.erro_obrigatorio
                teorNum != null && teorNum !in 0.0..25.0 -> R.string.erro_teor
                else -> null
            },
            volumeMl = when {
                ehVinho && volumeNum == null -> R.string.erro_obrigatorio
                volumeMl.isNotBlank() && (volumeNum == null || volumeNum <= 0) -> R.string.erro_volume
                else -> null
            },
            safra = if (safra.isNotBlank() && (safraNum == null || safraNum !in 1900..2100)) {
                R.string.erro_safra
            } else null
        )
    }

    /** Converte para a entidade. Só chame depois de [validar] sem erros. */
    fun paraProduto(): Produto = Produto(
        id = id,
        nome = nome.trim(),
        categoria = categoria,
        tipo = if (ehVinho) tipo.trim().ifBlank { null } else null,
        uva = if (ehVinho) uva.trim().ifBlank { null } else null,
        pais = if (ehVinho) pais.trim().ifBlank { null } else null,
        regiao = if (ehVinho) regiao.trim().ifBlank { null } else null,
        safra = if (ehVinho) safra.trim().toIntOrNull() else null,
        teorAlcoolico = if (ehVinho) teorAlcoolico.paraDouble() else null,
        volumeMl = volumeMl.trim().toIntOrNull(),
        preco = preco.paraDouble() ?: 0.0,
        estoque = estoque.trim().toInt(),
        caracteristicas = caracteristicas.trim().ifBlank { null },
        descricao = descricao.trim().ifBlank { null },
        imagemUrl = imagemUrl.trim().ifBlank { null }
    )

    companion object {
        fun de(produto: Produto) = ProdutoFormulario(
            id = produto.id,
            categoria = produto.categoria,
            nome = produto.nome,
            tipo = produto.tipo.orEmpty(),
            uva = produto.uva.orEmpty(),
            pais = produto.pais.orEmpty(),
            regiao = produto.regiao.orEmpty(),
            safra = produto.safra?.toString().orEmpty(),
            teorAlcoolico = produto.teorAlcoolico?.toString().orEmpty(),
            volumeMl = produto.volumeMl?.toString().orEmpty(),
            preco = produto.preco.toString(),
            estoque = produto.estoque.toString(),
            caracteristicas = produto.caracteristicas.orEmpty(),
            descricao = produto.descricao.orEmpty(),
            imagemUrl = produto.imagemUrl.orEmpty()
        )
    }
}

/** Aceita vírgula ou ponto como separador decimal ("159,90" ou "159.90"). */
private fun String.paraDouble(): Double? = trim().replace(',', '.').toDoubleOrNull()
