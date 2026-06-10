package com.igor.conectasolidario.model

import com.google.gson.annotations.SerializedName

data class GenericResponse(
    @SerializedName("erro", alternate = ["error"])
    val erro: Boolean = false,
    @SerializedName("message", alternate = ["mensagem"])
    val mensagem: String
)
