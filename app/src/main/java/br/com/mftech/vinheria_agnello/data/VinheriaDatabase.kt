package br.com.mftech.vinheria_agnello.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase

/** Banco local (SQLite via Room) do app. Singleton: use [obter]. */
@Database(entities = [Produto::class], version = 1, exportSchema = false)
abstract class VinheriaDatabase : RoomDatabase() {

    abstract fun produtoDao(): ProdutoDao

    companion object {
        @Volatile
        private var instancia: VinheriaDatabase? = null

        fun obter(context: Context): VinheriaDatabase =
            instancia ?: synchronized(this) {
                instancia ?: Room.databaseBuilder(
                    context.applicationContext,
                    VinheriaDatabase::class.java,
                    "vinheria.db"
                )
                    .addCallback(CargaInicial)
                    .build()
                    .also { instancia = it }
            }
    }

    /** Roda só quando o arquivo do banco é criado; grava o catálogo de [SEED_PRODUTOS]. */
    private object CargaInicial : RoomDatabase.Callback() {
        private const val SQL_INSERT =
            "INSERT INTO produtos (nome, categoria, tipo, uva, pais, regiao, safra, teor_alcoolico, " +
                "volume_ml, preco, estoque, caracteristicas, descricao, imagem_url) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"

        override fun onCreate(db: SupportSQLiteDatabase) {
            SEED_PRODUTOS.forEach { p ->
                db.execSQL(
                    SQL_INSERT,
                    arrayOf<Any?>(
                        p.nome, p.categoria.name, p.tipo, p.uva, p.pais, p.regiao, p.safra,
                        p.teorAlcoolico, p.volumeMl, p.preco, p.estoque,
                        p.caracteristicas, p.descricao, p.imagemUrl
                    )
                )
            }
        }
    }
}
