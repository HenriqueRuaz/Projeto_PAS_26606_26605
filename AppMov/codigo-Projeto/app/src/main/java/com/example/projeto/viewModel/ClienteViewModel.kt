package com.example.projeto.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projeto.api.RetrofitInstance
import com.example.projeto.model.Cliente
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ClienteViewModel : ViewModel() {

    private val _cliente = MutableStateFlow<Cliente?>(null)
    val cliente: StateFlow<Cliente?> = _cliente


    fun login(username: String, senha: String, callback: (Boolean) -> Unit) {
        viewModelScope.launch {
            try {
                val response = RetrofitInstance.api.login(
                    mapOf(
                        "username" to username,
                        "senha" to senha
                    )
                )

                _cliente.value = response   // ← LOGIN DEVOLVE DIRETAMENTE O CLIENTE
                callback(true)

            } catch (e: Exception) {
                callback(false)
            }
        }
    }

    fun register(cliente: Cliente, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            try {
                RetrofitInstance.api.register(cliente)  // ← NÃO DEVOLVE NADA
                onResult(true)
            } catch (e: Exception) {
                onResult(false)
            }
        }
    }

    fun recover(username: String, codigo: String, novaSenha: String, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            try {
                RetrofitInstance.api.recoverPassword(
                    mapOf(
                        "username" to username,
                        "codigo" to codigo,
                        "senha" to novaSenha
                    )
                )
                onResult(true)
            } catch (e: Exception) {
                onResult(false)
            }
        }
    }

    fun carregarCliente(idCliente: Int) {
        viewModelScope.launch {
            try {
                val response = RetrofitInstance.api.getClienteById(idCliente)

                // Agora response é ClienteResponse
                val cliente = response.data

                println("CLIENTE RECEBIDO = $cliente")
                println("ENDERECO RECEBIDO = ${cliente.endereco}")

                _cliente.value = cliente

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }



}
