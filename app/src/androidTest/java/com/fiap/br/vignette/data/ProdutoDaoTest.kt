package com.fiap.br.vignette.data

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ProdutoDaoTest {

    private lateinit var db: AppDatabase
    private lateinit var dao: ProdutoDao

    private val malbec = Produto(
        nome = "Malbec Reserva",
        categoria = "Tinto",
        uva = "Malbec",
        pais = "Argentina",
        safra = 2020,
        preco = 110.0,
        quantidadeEstoque = 5,
        descricao = "Teste"
    )

    @Before
    fun setUp() {
        db = Room.inMemoryDatabaseBuilder(ApplicationProvider.getApplicationContext(), AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        dao = db.produtoDao()
    }

    @After
    fun tearDown() {
        db.close()
    }

    @Test
    fun insereEBuscaPorId() = runTest {
        val id = dao.insert(malbec)

        val salvo = dao.getById(id)

        assertNotNull(salvo)
        assertEquals("Malbec Reserva", salvo!!.nome)
        assertEquals(2020, salvo.safra)
    }

    @Test
    fun listaTodosOrdenadosPorNome() = runTest {
        dao.insertAll(produtosExemplo)

        val todos = dao.getAll().first()

        assertEquals(produtosExemplo.size, todos.size)
        assertEquals(todos.map { it.nome }.sorted(), todos.map { it.nome })
    }

    @Test
    fun atualizaProduto() = runTest {
        val id = dao.insert(malbec)

        dao.update(malbec.copy(id = id, preco = 99.9, quantidadeEstoque = 2))

        val atualizado = dao.getById(id)!!
        assertEquals(99.9, atualizado.preco, 0.001)
        assertEquals(2, atualizado.quantidadeEstoque)
    }

    @Test
    fun excluiProduto() = runTest {
        val id = dao.insert(malbec)

        dao.delete(malbec.copy(id = id))

        assertNull(dao.getById(id))
        assertTrue(dao.getAll().first().isEmpty())
    }

    @Test
    fun buscaPorNomeParcial() = runTest {
        dao.insertAll(produtosExemplo)
        dao.insert(malbec)

        val resultado = dao.searchByName("reserva").first()

        assertEquals(listOf("Malbec Reserva", "Reserva Nostalgia"), resultado.map { it.nome })
    }

    @Test
    fun safraPodeSerNula() = runTest {
        val id = dao.insert(malbec.copy(safra = null))

        assertNull(dao.getById(id)!!.safra)
    }
}
