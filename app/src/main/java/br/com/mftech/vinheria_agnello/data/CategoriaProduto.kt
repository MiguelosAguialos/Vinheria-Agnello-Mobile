package br.com.mftech.vinheria_agnello.data

/**
 * Categoria de um [Produto] do estoque.
 * Room grava o enum pelo nome (VINHO / ACESSORIO) na coluna `categoria`.
 */
enum class CategoriaProduto {
    VINHO,
    ACESSORIO
}

/** Tipos de vinho, os mesmos da tabela TB_Tipo_Vinho do Azure SQL. */
val TIPOS_VINHO = listOf("Tinto", "Branco", "Rosé", "Espumante", "Fortificado")
