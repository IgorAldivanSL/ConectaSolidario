package com.igor.conectasolidario.api

import com.igor.conectasolidario.LoginResponse
import com.igor.conectasolidario.model.Ong
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    //LOGIN
    @GET("login.php")
    suspend fun login(
        @Query("usuario") usuario: String,
        @Query("senha") senha: String
    ): retrofit2.Response<LoginResponse>

    @GET("login_admin.php")
    suspend fun loginAdmin(
        @Query("usuario") usuario: String,
        @Query("senha") senha: String
    ): retrofit2.Response<LoginResponse>

    //ONGs
    @GET("ongs.php")
    suspend fun listarOngs(
        @Query("usuario_id") usuarioId: Int? = null
    ): retrofit2.Response<List<Ong>>

    //Necessidades
    @GET("necessidades.php")
    suspend fun listarNecessidades(
        @Query("ong_id") ongId: Int? = null,
        @Query("usuario_id") usuarioId: Int? = null
    ): retrofit2.Response<List<com.igor.conectasolidario.model.Necessidade>>

    //Stats
    @GET("dashboard_stats_admin.php")
    suspend fun getAdminStats(): retrofit2.Response<com.igor.conectasolidario.model.AdminStatsResponse>

    @GET("dashboard_stats_ong.php")
    suspend fun getOngStats(
        @Query("usuario_id") usuarioId: Int
    ): retrofit2.Response<com.igor.conectasolidario.model.OngStatsResponse>

    //Registrar Doacao
    @retrofit2.http.FormUrlEncoded
    @retrofit2.http.POST("registrar_doacao.php")
    suspend fun registrarDoacao(
        @retrofit2.http.Field("ong_id") ongId: Int,
        @retrofit2.http.Field("usuario_id") usuarioId: Int? = null
    ): retrofit2.Response<com.igor.conectasolidario.model.GenericResponse>

    //Registrar Usuario
    @retrofit2.http.FormUrlEncoded
    @retrofit2.http.POST("registrar.php")
    suspend fun registrar(
        @retrofit2.http.Field("nome") nome: String,
        @retrofit2.http.Field("cpf") cpf: String,
        @retrofit2.http.Field("email") email: String,
        @retrofit2.http.Field("telefone") telefone: String,
        @retrofit2.http.Field("senha") senha: String,
        @retrofit2.http.Field("tipo") tipo: String
    ): retrofit2.Response<com.igor.conectasolidario.model.GenericResponse>

    // ================= CRUD ADMIN =================

    @retrofit2.http.FormUrlEncoded
    @retrofit2.http.POST("criar_ong.php")
    suspend fun criarOng(
        @retrofit2.http.Field("nome") nome: String,
        @retrofit2.http.Field("cnpj") cnpj: String?,
        @retrofit2.http.Field("descricao") descricao: String,
        @retrofit2.http.Field("telefone") telefone: String?,
        @retrofit2.http.Field("email") email: String?,
        @retrofit2.http.Field("endereco") endereco: String?,
        @retrofit2.http.Field("imagem") imagem: String?,
        @retrofit2.http.Field("categoria") categoria: String,
        @retrofit2.http.Field("usuario_id") usuarioId: Int? = null
    ): retrofit2.Response<com.igor.conectasolidario.model.GenericResponse>

    @retrofit2.http.FormUrlEncoded
    @retrofit2.http.POST("excluir_ong.php")
    suspend fun excluirOng(
        @retrofit2.http.Field("ong_id") ongId: Int
    ): retrofit2.Response<com.igor.conectasolidario.model.GenericResponse>

    @retrofit2.http.FormUrlEncoded
    @retrofit2.http.POST("criar_necessidade.php")
    suspend fun criarNecessidade(
        @retrofit2.http.Field("ong_id") ongId: Int,
        @retrofit2.http.Field("titulo") titulo: String,
        @retrofit2.http.Field("descricao") descricao: String?,
        @retrofit2.http.Field("tipo_item") tipoItem: String?,
        @retrofit2.http.Field("quantidade") quantidade: Int?
    ): retrofit2.Response<com.igor.conectasolidario.model.GenericResponse>

    @retrofit2.http.FormUrlEncoded
    @retrofit2.http.POST("excluir_necessidade.php")
    suspend fun excluirNecessidade(
        @retrofit2.http.Field("necessidade_id") necessidadeId: Int
    ): retrofit2.Response<com.igor.conectasolidario.model.GenericResponse>

    @retrofit2.http.FormUrlEncoded
    @retrofit2.http.POST("editar_ong.php")
    suspend fun editarOng(
        @retrofit2.http.Field("id") id: Int,
        @retrofit2.http.Field("nome") nome: String,
        @retrofit2.http.Field("cnpj") cnpj: String?,
        @retrofit2.http.Field("descricao") descricao: String,
        @retrofit2.http.Field("telefone") telefone: String?,
        @retrofit2.http.Field("email") email: String?,
        @retrofit2.http.Field("endereco") endereco: String?,
        @retrofit2.http.Field("imagem") imagem: String?,
        @retrofit2.http.Field("categoria") categoria: String
    ): retrofit2.Response<com.igor.conectasolidario.model.GenericResponse>

    @retrofit2.http.FormUrlEncoded
    @retrofit2.http.POST("editar_necessidade.php")
    suspend fun editarNecessidade(
        @retrofit2.http.Field("id") id: Int,
        @retrofit2.http.Field("ong_id") ongId: Int,
        @retrofit2.http.Field("titulo") titulo: String,
        @retrofit2.http.Field("descricao") descricao: String?,
        @retrofit2.http.Field("tipo_item") tipoItem: String?,
        @retrofit2.http.Field("quantidade") quantidade: Int?
    ): retrofit2.Response<com.igor.conectasolidario.model.GenericResponse>
}