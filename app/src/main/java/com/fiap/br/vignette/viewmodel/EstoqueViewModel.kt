package com.fiap.br.vignette.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.fiap.br.vignette.data.AppDatabase
import com.fiap.br.vignette.data.Produto
import com.fiap.br.vignette.data.ProdutoRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class EstoqueViewModel(private val repository: ProdutoRepository) : ViewModel() {

    val busca = MutableStateFlow("")

    val produtos: StateFlow<List<Produto>> = busca
        .flatMapLatest { if (it.isBlank()) repository.listar() else repository.buscar(it.trim()) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        viewModelScope.launch { repository.popularSeVazio() }
    }

    suspend fun buscarPorId(id: Long): Produto? = repository.buscarPorId(id)

    fun salvar(produto: Produto) {
        viewModelScope.launch { repository.salvar(produto) }
    }

    fun excluir(produto: Produto) {
        viewModelScope.launch { repository.excluir(produto) }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val dao = AppDatabase.getInstance(checkNotNull(this[APPLICATION_KEY])).produtoDao()
                EstoqueViewModel(ProdutoRepository(dao))
            }
        }
    }
}
