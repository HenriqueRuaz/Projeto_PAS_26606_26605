package com.example.projeto.model

data class Cliente(
    val id: Int? = null,
    val username: String,
    val endereco: String,
    val senha: String,
    val codigo: String
)