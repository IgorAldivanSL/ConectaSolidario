package com.igor.conectasolidario.model

data class Ong(
    val id: Int,
    val nome: String,
    val descricao: String,
    val telefone: String,
    val email: String,
    val endereco: String,
    val imagem: String
)