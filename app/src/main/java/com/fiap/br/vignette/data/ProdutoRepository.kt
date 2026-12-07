package com.fiap.br.vignette.data

import kotlinx.coroutines.flow.Flow

class ProdutoRepository(private val dao: ProdutoDao) {

    fun listar(): Flow<List<Produto>> = dao.getAll()

    fun buscar(nome: String): Flow<List<Produto>> = dao.searchByName(nome)

    suspend fun buscarPorId(id: Long): Produto? = dao.getById(id)

    suspend fun salvar(produto: Produto) {
        if (produto.id == 0L) dao.insert(produto) else dao.update(produto)
    }

    suspend fun excluir(produto: Produto) = dao.delete(produto)

    suspend fun popularSeVazio() {
        if (dao.count() == 0) dao.insertAll(produtosExemplo)
    }
}
