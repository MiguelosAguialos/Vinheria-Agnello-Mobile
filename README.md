# Vinheria Agnello — Mobile

Aplicativo Android da **Vinheria Agnello**, desenvolvido para o PBL da FIAP (Engenharia de Software). Kotlin + Jetpack Compose + Material 3, navegação com Navigation3.

- **Web (Java/JSP + Azure SQL):** https://github.com/NGDMN/Vinheria-Agnello-WEB

## Telas

| Tela | Descrição |
|---|---|
| Login / Cadastro | Fluxo de autenticação (protótipo, sem back-end) |
| Home | Vitrine de rótulos; o ícone de estoque na barra superior abre o módulo de estoque |
| Estoque | Lista de produtos com preço, quantidade e selo **Esgotado**; editar e excluir (com confirmação) |
| Novo / Editar produto | Formulário com validação |

## Persistência local (Room) — Sprint 4

O estoque é gravado em um banco SQLite local (`vinheria.db`), acessado pela biblioteca **Room 2.8.5** com **KSP**.

```
data/
├── CategoriaProduto.kt    # enum VINHO / ACESSORIO + lista de tipos de vinho
├── Produto.kt             # @Entity (tabela `produtos`)
├── ProdutoDao.kt          # @Dao: inserir, listar (Flow), buscarPorId, atualizar, excluir
├── VinheriaDatabase.kt    # @Database (singleton) + carga inicial
├── ProdutoRepository.kt   # única porta de entrada para os dados
└── SeedProdutos.kt        # os 8 rótulos reais do dml_agnello.sql
ui/estoque/
├── EstoqueViewModel.kt    # StateFlow da lista + salvar/excluir em coroutines
├── ProdutoFormulario.kt   # estado do formulário e validação
├── EstoqueScreen.kt       # listagem
└── ProdutoFormScreen.kt   # cadastro e edição
```

**Entidade `Produto`:** espelha as colunas da `TB_Vinho` do Azure SQL (nome, tipo, uva, país, região, safra, teor alcoólico, volume, preço, estoque, características, descrição, imagem) e acrescenta `categoria` (`VINHO` ou `ACESSORIO`) para cobrir os produtos relacionados. Os campos específicos de vinho são opcionais para acessórios. A coluna `ativo` não existe: aqui a exclusão é física.

**Carga inicial:** na primeira vez que o banco é criado, o `onCreate` do `VinheriaDatabase` grava os 8 vinhos do `database/dml_agnello.sql` do repositório Web. Acessórios são cadastrados pelo próprio app.

**Validações do formulário** (as mesmas constraints da `TB_Vinho`): preço ≥ 0, estoque ≥ 0, teor alcoólico entre 0 e 25, volume > 0, safra entre 1900 e 2100. Para vinhos, tipo, uva, país, teor e volume são obrigatórios.

### Como rodar

1. Abra o projeto no Android Studio e aguarde o sync do Gradle.
2. Execute em um emulador ou aparelho (minSdk 28).
3. Faça login (a tela ainda não valida credenciais) e toque no ícone de estoque na Home.

Para ver o banco: **View → Tool Windows → App Inspection → Database Inspector**, com o app em execução.
