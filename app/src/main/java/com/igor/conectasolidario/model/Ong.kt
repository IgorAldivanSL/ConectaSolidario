package com.igor.conectasolidario.model

data class Ong(
    val id: Int,
    val nome: String,
    val cnpj: String? = null,
    val descricao: String,
    val telefone: String? = null,
    val email: String? = null,
    val endereco: String? = null,
    val imagem: String? = null,
    val categoria: String? = null,
    val usuarioId: Int? = null
)