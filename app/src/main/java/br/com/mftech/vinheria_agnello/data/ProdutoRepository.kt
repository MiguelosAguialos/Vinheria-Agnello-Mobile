package br.com.mftech.vinheria_agnello.data

import kotlinx.coroutines.flow.Flow

/** Único ponto de acesso aos dados de estoque para as camadas acima (ViewModel). */
class ProdutoRepository(private val dao: ProdutoDao) {

    val produtos: Flow<List<Produto>> = dao.listar()

    suspend fun buscarPorId(id: Long): Produto? = dao.buscarPorId(id)

    /** Insere se o produto é novo (id = 0); caso contrário, atualiza. */
    suspend fun salvar(produto: Produto) {
        if (produto.id == 0L) dao.inserir(produto) else dao.atualizar(produto)
    }

    suspend fun excluir(produto: Produto) = dao.excluir(produto)
}
