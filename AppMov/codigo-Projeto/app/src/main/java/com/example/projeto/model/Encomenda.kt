package com.example.projeto.model

data class Encomenda(
    val id: Int,
    val id_cliente: Int,
    val total: Double,
    val tempo_estimado: String,
    val itens: List<ItemEncomenda> = emptyList() // ← Adiciona isto

)