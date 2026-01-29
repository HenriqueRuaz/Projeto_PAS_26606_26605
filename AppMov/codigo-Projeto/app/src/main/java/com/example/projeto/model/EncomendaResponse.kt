package com.example.projeto.model

data class EncomendaResponse(
    val id: Int,
    val id_cliente: Int,
    val total: Double,
    val tempo_estimado: String,
    val itens: List<ItemEncomendaResponse>
)