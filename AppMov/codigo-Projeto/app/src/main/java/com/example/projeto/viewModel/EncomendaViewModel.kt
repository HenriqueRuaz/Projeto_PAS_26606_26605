package com.example.projeto.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projeto.api.RetrofitInstance
import com.example.projeto.api.RetrofitInstance.api
import com.example.projeto.model.Encomenda
import com.example.projeto.model.EncomendaRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class EncomendaViewModel : ViewModel() {

    private val _encomendas = MutableStateFlow<List<Encomenda>>(emptyList())
    val encomendas: StateFlow<List<Encomenda>> = _encomendas

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _ultimaEncomendaCriada = MutableStateFlow<Encomenda?>(null)
    val ultimaEncomendaCriada: StateFlow<Encomenda?> = _ultimaEncomendaCriada

    // ---------------------------------------------------------
    // Criar encomenda
    // ---------------------------------------------------------
    fun criarEncomenda(request: EncomendaRequest, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null

            try {
                val response = RetrofitInstance.api.criarEncomenda(request)
                _ultimaEncomendaCriada.value = response
                onResult(true)
            } catch (e: Exception) {
                e.printStackTrace()
                _error.value = "Erro ao criar encomenda"
                onResult(false)
            } finally {
                _loading.value = false
            }
        }
    }

    // ---------------------------------------------------------
    // Listar encomendas de um cliente
    // ---------------------------------------------------------
    fun carregarEncomendasDoCliente(idCliente: Int) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null

            try {
                val response = RetrofitInstance.api.getEncomendasByCliente(idCliente)
                _encomendas.value = response
            } catch (e: Exception) {
                e.printStackTrace()
                _error.value = "Erro ao carregar encomendas"
            } finally {
                _loading.value = false
            }
        }
    }

    // ---------------------------------------------------------
    // Atualizar encomenda (ex: tempo estimado)
    // ---------------------------------------------------------
    fun atualizarEncomenda(idEncomenda: Int, dados: Map<String, Any>, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null

            try {
                RetrofitInstance.api.atualizarEncomenda(idEncomenda, dados)
                onResult(true)
            } catch (e: Exception) {
                e.printStackTrace()
                _error.value = "Erro ao atualizar encomenda"
                onResult(false)
            } finally {
                _loading.value = false
            }
        }
    }

    fun carregarEncomendasComItens(idCliente: Int) {
        viewModelScope.launch {
            try {
                val response = api.getEncomendasComItens(idCliente)
                _encomendas.value = response
            } catch (e: Exception) {
                _encomendas.value = emptyList()
            }
        }
    }

    fun definirTempo(idEncomenda: Int, tempo: String, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            try {
                RetrofitInstance.api.definirTempo(idEncomenda, mapOf("tempo_estimado" to tempo))
                onResult(true)
            } catch (e: Exception) {
                e.printStackTrace()
                onResult(false)
            }
        }
    }

    // ---------------------------------------------------------
    // Remover encomenda
    // ---------------------------------------------------------
    fun removerEncomenda(idEncomenda: Int, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null

            try {
                RetrofitInstance.api.removerEncomenda(idEncomenda)
                onResult(true)
            } catch (e: Exception) {
                e.printStackTrace()
                _error.value = "Erro ao remover encomenda"
                onResult(false)
            } finally {
                _loading.value = false
            }
        }
    }
}