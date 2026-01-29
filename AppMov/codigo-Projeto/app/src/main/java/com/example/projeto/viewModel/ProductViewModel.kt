package com.example.projeto.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projeto.api.RetrofitInstance
import com.example.projeto.model.Produto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {

    private val _produtos = MutableStateFlow<List<Produto>>(emptyList())
    val produtos: StateFlow<List<Produto>> = _produtos

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    init {
        carregarProdutos()
    }

    fun carregarProdutos() {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null

            try {
                val response = RetrofitInstance.api.getProdutos()
                _produtos.value = response
            } catch (e: Exception) {
                e.printStackTrace()
                _error.value = "Erro ao carregar produtos"
            } finally {
                _loading.value = false
            }
        }
    }
}