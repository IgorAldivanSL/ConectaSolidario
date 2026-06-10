package com.igor.conectasolidario.model

import com.google.gson.annotations.SerializedName

data class Necessidade(
    val id: Int,
    @SerializedName("ong_id") val ongId: Int,
    val titulo: String,
    val descricao: String? = null,
    @SerializedName("tipo_item") val tipoItem: String? = null,
    val quantidade: Int? = null
)