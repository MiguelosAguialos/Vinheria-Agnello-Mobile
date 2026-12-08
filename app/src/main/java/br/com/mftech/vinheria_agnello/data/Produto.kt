package br.com.mftech.vinheria_agnello.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Produto do estoque da Vinheria Agnello (tabela local `produtos`).
 *
 * Espelha as colunas da TB_Vinho do Azure SQL. Como o estoque também controla
 * "produtos relacionados" (acessórios), os campos específicos de vinho são
 * opcionais e [categoria] diferencia os dois casos.
 * Aqui a exclusão é física (@Delete), por isso não existe a coluna `ativo`.
 */
@Entity(tableName = "produtos")
data class Produto(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val nome: String,
    val categoria: CategoriaProduto,
    val tipo: String? = null,
    val uva: String? = null,
    val pais: String? = null,
    val regiao: String? = null,
    val safra: Int? = null,
    @ColumnInfo(name = "teor_alcoolico") val teorAlcoolico: Double? = null,
    @ColumnInfo(name = "volume_ml") val volumeMl: Int? = null,
    val preco: Double,
    val estoque: Int,
    val caracteristicas: String? = null,
    val descricao: String? = null,
    @ColumnInfo(name = "imagem_url") val imagemUrl: String? = null
) {
    val esgotado: Boolean get() = estoque <= 0
}
