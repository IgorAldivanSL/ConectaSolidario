package com.igor.conectasolidario.repository

import com.igor.conectasolidario.api.RetrofitClient
import com.igor.conectasolidario.LoginResponse

class AuthRepository {
    private val api = RetrofitClient.instance

    suspend fun login(usuario: String, senha: String): Result<LoginResponse?> {
        return try {
            val response = api.login(usuario, senha)
            if (response.isSuccessful) {
                // If the user isn't found, the API might return an empty object, array, or null.
                // We assume successful login if the object has an ID.
                val user = response.body()
                if (user != null && user.usuarioId != 0) {
                    Result.success(user)
                } else {
                    Result.failure(Exception("Usuário ou senha incorretos"))
                }
            } else {
                Result.failure(Exception("Erro no servidor: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun loginAdmin(usuario: String, senha: String): Result<LoginResponse?> {
        return try {
            val response = api.loginAdmin(usuario, senha)
            if (response.isSuccessful) {
                val user = response.body()
                if (user != null && user.usuarioId != 0) {
                    Result.success(user)
                } else {
                    Result.failure(Exception("Usuário ou senha incorretos ou sem privilégios de Admin"))
                }
            } else {
                Result.failure(Exception("Erro no servidor: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun registrar(nome: String, cpf: String, email: String, telefone: String, senha: String, tipo: String): Result<com.igor.conectasolidario.model.GenericResponse> {
        return try {
            val response = api.registrar(nome, cpf, email, telefone, senha, tipo)
            if (response.isSuccessful && response.body()?.erro == false) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception(response.body()?.mensagem ?: "Erro no cadastro"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
