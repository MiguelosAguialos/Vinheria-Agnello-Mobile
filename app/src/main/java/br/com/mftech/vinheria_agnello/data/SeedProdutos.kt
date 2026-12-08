package br.com.mftech.vinheria_agnello.data

/**
 * Catálogo inicial: os 8 rótulos reais do `database/dml_agnello.sql` (Vinheria-Agnello-WEB).
 * Carregado uma única vez, na criação do banco local.
 */
val SEED_PRODUTOS = listOf(
    Produto(
        nome = "Catena Malbec", categoria = CategoriaProduto.VINHO, tipo = "Tinto",
        uva = "Malbec", pais = "Argentina", regiao = "Mendoza", safra = 2021,
        teorAlcoolico = 13.5, volumeMl = 750, preco = 159.90, estoque = 24,
        caracteristicas = "Encorpado, frutas negras, toque de baunilha",
        descricao = "Malbec de altitude de Mendoza, com notas de ameixa, amora e violeta. Taninos macios e passagem por barrica de carvalho francês.",
        imagemUrl = "img/vinhos/Catena.jpeg"
    ),
    Produto(
        nome = "Casillero del Diablo Cabernet Sauvignon", categoria = CategoriaProduto.VINHO, tipo = "Tinto",
        uva = "Cabernet Sauvignon", pais = "Chile", regiao = "Valle Central", safra = 2022,
        teorAlcoolico = 13.5, volumeMl = 750, preco = 69.90, estoque = 40,
        caracteristicas = "Médio corpo, cassis, pimenta",
        descricao = "Cabernet Sauvignon chileno com aromas de cassis e cereja escura, notas de pimenta e taninos equilibrados.",
        imagemUrl = "img/vinhos/Casillero.jpeg"
    ),
    Produto(
        nome = "Esporão Reserva Tinto", categoria = CategoriaProduto.VINHO, tipo = "Tinto",
        uva = "Aragonez, Trincadeira, Cabernet Sauvignon, Alicante Bouschet", pais = "Portugal", regiao = "Alentejo", safra = 2020,
        teorAlcoolico = 14.5, volumeMl = 750, preco = 219.90, estoque = 12,
        caracteristicas = "Encorpado, frutas maduras, especiarias",
        descricao = "Blend alentejano com fruta madura, especiarias e notas tostadas. Estrutura firme e final persistente.",
        imagemUrl = "img/vinhos/Esporao.jpeg"
    ),
    Produto(
        nome = "Miolo Lote 43", categoria = CategoriaProduto.VINHO, tipo = "Tinto",
        uva = "Merlot, Cabernet Sauvignon", pais = "Brasil", regiao = "Vale dos Vinhedos", safra = 2020,
        teorAlcoolico = 13.5, volumeMl = 750, preco = 289.90, estoque = 0,
        caracteristicas = "Elegante, frutas vermelhas, tostado",
        descricao = "Ícone da Serra Gaúcha, produzido apenas em safras excepcionais. Frutas vermelhas maduras, notas tostadas e grande complexidade.",
        imagemUrl = "img/vinhos/Miolo.jpeg"
    ),
    Produto(
        nome = "Cloudy Bay Sauvignon Blanc", categoria = CategoriaProduto.VINHO, tipo = "Branco",
        uva = "Sauvignon Blanc", pais = "Nova Zelândia", regiao = "Marlborough", safra = 2023,
        teorAlcoolico = 13.5, volumeMl = 750, preco = 349.90, estoque = 8,
        caracteristicas = "Fresco, cítrico, maracujá",
        descricao = "Referência mundial de Sauvignon Blanc. Aromas de maracujá, limão e ervas frescas, com acidez vibrante.",
        imagemUrl = "img/vinhos/CloudyBay.jpeg"
    ),
    Produto(
        nome = "Miraval Rosé", categoria = CategoriaProduto.VINHO, tipo = "Rosé",
        uva = "Cinsault, Grenache, Syrah, Rolle", pais = "França", regiao = "Provence", safra = 2023,
        teorAlcoolico = 13.0, volumeMl = 750, preco = 299.90, estoque = 15,
        caracteristicas = "Leve, morango, floral",
        descricao = "Rosé provençal de cor pálida, com notas de morango, pêssego e flores brancas. Seco e refrescante.",
        imagemUrl = "img/vinhos/Miraval.jpeg"
    ),
    Produto(
        nome = "Chandon Brut", categoria = CategoriaProduto.VINHO, tipo = "Espumante",
        uva = "Chardonnay, Pinot Noir, Riesling Itálico", pais = "Brasil", regiao = "Serra Gaúcha", safra = null,
        teorAlcoolico = 12.0, volumeMl = 750, preco = 119.90, estoque = 30,
        caracteristicas = "Borbulhas finas, maçã verde, brioche",
        descricao = "Espumante pelo método charmat, com perlage fina, notas de maçã verde, frutas cítricas e leve toque de pão.",
        imagemUrl = "img/vinhos/Chandon.jpeg"
    ),
    Produto(
        nome = "Taylor's 10 Year Old Tawny", categoria = CategoriaProduto.VINHO, tipo = "Fortificado",
        uva = "Touriga Nacional, Touriga Franca, Tinta Roriz", pais = "Portugal", regiao = "Douro", safra = null,
        teorAlcoolico = 20.0, volumeMl = 750, preco = 329.90, estoque = 6,
        caracteristicas = "Doce, frutas secas, caramelo",
        descricao = "Vinho do Porto envelhecido em barris por cerca de 10 anos. Notas de frutas secas, caramelo e especiarias.",
        imagemUrl = "img/vinhos/Taylor.jpeg"
    )
)
