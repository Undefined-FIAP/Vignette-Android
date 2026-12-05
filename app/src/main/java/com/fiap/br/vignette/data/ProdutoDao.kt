package com.fiap.br.vignette.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ProdutoDao {

    @Insert
    suspend fun insert(produto: Produto): Long

    @Insert
    suspend fun insertAll(produtos: List<Produto>)

    @Update
    suspend fun update(produto: Produto)

    @Delete
    suspend fun delete(produto: Produto)

    @Query("SELECT * FROM produtos ORDER BY nome")
    fun getAll(): Flow<List<Produto>>

    @Query("SELECT * FROM produtos WHERE id = :id")
    suspend fun getById(id: Long): Produto?

    @Query("SELECT * FROM produtos WHERE nome LIKE '%' || :nome || '%' ORDER BY nome")
    fun searchByName(nome: String): Flow<List<Produto>>

    @Query("SELECT COUNT(*) FROM produtos")
    suspend fun count(): Int
}
