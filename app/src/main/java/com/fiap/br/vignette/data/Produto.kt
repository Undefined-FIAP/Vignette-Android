package com.fiap.br.vignette.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "produtos")
data class Produto(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val nome: String,
    val categoria: String,
    val uva: String,
    val pais: String,
    val safra: Int?,
    val preco: Double,
    val quantidadeEstoque: Int,
    val descricao: String
)

val categoriasProduto = listOf("Tinto", "Branco", "Rosé", "Espumante", "Acessório")
