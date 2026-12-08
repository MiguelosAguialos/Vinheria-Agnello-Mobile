package br.com.mftech.vinheria_agnello.ui.estoque

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import br.com.mftech.vinheria_agnello.data.Produto
import br.com.mftech.vinheria_agnello.data.ProdutoRepository
import br.com.mftech.vinheria_agnello.data.VinheriaDatabase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * Estado e ações do estoque. Compartilhado entre a listagem e o formulário
 * (as duas telas pegam a mesma instância, escopada na Activity).
 */
class EstoqueViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = ProdutoRepository(
        VinheriaDatabase.obter(application).produtoDao()
    )

    val produtos: StateFlow<List<Produto>> = repository.produtos
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    suspend fun buscarPorId(id: Long): Produto? = repository.buscarPorId(id)

    fun salvar(produto: Produto) {
        viewModelScope.launch { repository.salvar(produto) }
    }

    fun excluir(produto: Produto) {
        viewModelScope.launch { repository.excluir(produto) }
    }
}
