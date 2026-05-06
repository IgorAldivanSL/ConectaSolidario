package com.igor.conectasolidario.model

data class Necessidade(
    val id: Int,
    val ongId: Int,
    val titulo: String,
    val descricao: String,
    val tipoItem: String,
    val quantidade: Int
)