package br.com.mftech.vinheria_agnello.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

/** Operações de CRUD sobre a tabela `produtos`. */
@Dao
interface ProdutoDao {

    @Insert
    suspend fun inserir(produto: Produto): Long

    @Query("SELECT * FROM produtos ORDER BY categoria, nome")
    fun listar(): Flow<List<Produto>>

    @Query("SELECT * FROM produtos WHERE id = :id")
    suspend fun buscarPorId(id: Long): Produto?

    @Update
    suspend fun atualizar(produto: Produto)

    @Delete
    suspend fun excluir(produto: Produto)
}
