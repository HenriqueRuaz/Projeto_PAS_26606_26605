package com.example.projeto.model

data class ItemEncomenda(
    val id: Int,
    val id_encomenda: Int,
    val id_produto: Int?,
    val id_menu: Int?,
    val quantidade: Int,
    val preco_unitario: Double
)