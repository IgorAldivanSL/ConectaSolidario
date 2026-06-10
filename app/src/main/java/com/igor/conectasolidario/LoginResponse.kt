package com.igor.conectasolidario

data class LoginResponse(
    val usuarioId: Int,
    val usuarioNome: String,
    val usuarioEmail: String,
    val usuarioCpf: String?,
    val usuarioTelefone: String?,
    val usuarioTipo: String?
)