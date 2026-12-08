package br.com.mftech.vinheria_agnello

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.ui.NavDisplay
import br.com.mftech.vinheria_agnello.screen.HomeScreen
import br.com.mftech.vinheria_agnello.screen.LoginScreen
import br.com.mftech.vinheria_agnello.screen.SignupScreen
import br.com.mftech.vinheria_agnello.ui.estoque.EstoqueScreen
import br.com.mftech.vinheria_agnello.ui.estoque.ProdutoFormScreen
import kotlinx.serialization.Serializable

@Serializable
data object Home: NavKey
@Serializable
data object Login: NavKey
@Serializable
data object Signup: NavKey
@Serializable
data object Estoque: NavKey
// produtoId nulo = cadastro de produto novo; com valor = edição
@Serializable
data class ProdutoForm(val produtoId: Long? = null): NavKey
@Serializable
data object Error: NavKey

@Composable
fun NavigationWrapper(){
    // O app sempre começa no Login: é a porta de entrada do fluxo de autenticação.
    val backStack = rememberNavBackStack(Login)

    // Volta para a tela se ela ja estiver na pilha; caso contrario, empilha
    fun navigateTo(key: NavKey) {
        val index = backStack.lastIndexOf(key)
        if (index >= 0) {
            while (backStack.size > index + 1) backStack.removeAt(backStack.lastIndex)
        } else {
            backStack.add(key)
        }
    }

    // Usado só no login bem-sucedido: esvazia a pilha inteira (Login, Signup,
    // o que mais tiver) e deixa só a Home. Sem isso, apertar "voltar" na Home
    // levaria de volta pro Login, o que não faz sentido depois de autenticado.
    fun navigateToHomeAfterLogin() {
        backStack.clear()
        backStack.add(Home)
    }

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull()},
        entryProvider = { key ->
            when(key){
                is Home -> NavEntry(key){
                    HomeScreen(onAbrirEstoque = { navigateTo(Estoque) })
                }
                is Login -> NavEntry(key){
                    LoginScreen(
                        navigateToHome = { navigateToHomeAfterLogin() },
                        navigateToSignup = { navigateTo(Signup) }
                    )
                }
                is Signup -> NavEntry(key){
                    SignupScreen(
                        navigateToLogin = { navigateTo(Login) }
                    )
                }
                is Estoque -> NavEntry(key){
                    EstoqueScreen(
                        onVoltar = { backStack.removeLastOrNull() },
                        onNovo = { backStack.add(ProdutoForm()) },
                        onEditar = { id -> backStack.add(ProdutoForm(id)) }
                    )
                }
                is ProdutoForm -> NavEntry(key){
                    ProdutoFormScreen(
                        produtoId = key.produtoId,
                        onVoltar = { backStack.removeLastOrNull() }
                    )
                }
                else -> NavEntry(key = Error){
                    Text("Error :(")
                }
            }
        }
    )
}
