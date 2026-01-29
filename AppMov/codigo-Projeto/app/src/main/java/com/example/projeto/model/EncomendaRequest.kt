package com.example.projeto.model

data class EncomendaRequest(
    val id_cliente: Int,
    val produtos: List<ProdutoItem>,
    val menus: List<MenuItem>
)
