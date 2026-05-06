package com.igor.conectasolidario.api

import com.igor.conectasolidario.LoginResponse
import com.igor.conectasolidario.model.Ong
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    //LOGIN
    @GET("login.php")
    fun login(
        @Query("usuario") usuario: String,
        @Query("senha") senha: String
    ): Call<LoginResponse>

    @GET("login_admin.php")
    fun loginAdmin(
        @Query("usuario") usuario: String,
        @Query("senha") senha: String
    ): Call<LoginResponse>

    //ONGs
    @GET("ongs.php")
    fun listarOngs(): Call<List<Ong>>
}