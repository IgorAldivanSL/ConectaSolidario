package com.igor.conectasolidario.repository

import com.igor.conectasolidario.api.RetrofitClient
import com.igor.conectasolidario.model.Ong
import com.igor.conectasolidario.model.Necessidade
import com.igor.conectasolidario.model.GenericResponse

class OngRepository {
    private val api = RetrofitClient.instance

    suspend fun listarOngs(usuarioId: Int? = null): Result<List<Ong>> {
        return try {
            val response = api.listarOngs(usuarioId)
            if (response.isSuccessful) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(Exception("Erro no servidor: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun listarNecessidades(ongId: Int? = null, usuarioId: Int? = null): Result<List<Necessidade>> {
        return try {
            val response = api.listarNecessidades(ongId, usuarioId)
            if (response.isSuccessful) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(Exception("Erro no servidor: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // ================= CRUD ADMIN =================

    suspend fun criarOng(ong: Ong): Result<GenericResponse> {
        return try {
            val response = api.criarOng(
                nome = ong.nome,
                cnpj = ong.cnpj,
                descricao = ong.descricao,
                telefone = ong.telefone,
                email = ong.email,
                endereco = ong.endereco,
                imagem = ong.imagem,
                categoria = ong.categoria ?: "Todas",
                usuarioId = ong.usuarioId
            )
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Erro ao criar ONG"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun excluirOng(ongId: Int): Result<GenericResponse> {
        return try {
            val response = api.excluirOng(ongId)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Erro ao excluir ONG"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun criarNecessidade(necessidade: Necessidade): Result<GenericResponse> {
        return try {
            val response = api.criarNecessidade(
                ongId = necessidade.ongId,
                titulo = necessidade.titulo,
                descricao = necessidade.descricao,
                tipoItem = necessidade.tipoItem,
                quantidade = necessidade.quantidade
            )
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Erro ao criar necessidade"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun excluirNecessidade(necessidadeId: Int): Result<GenericResponse> {
        return try {
            val response = api.excluirNecessidade(necessidadeId)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Erro ao excluir necessidade"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun editarOng(ong: Ong): Result<GenericResponse> {
        return try {
            val response = api.editarOng(
                id = ong.id,
                nome = ong.nome,
                cnpj = ong.cnpj,
                descricao = ong.descricao,
                telefone = ong.telefone,
                email = ong.email,
                endereco = ong.endereco,
                imagem = ong.imagem,
                categoria = ong.categoria ?: "Todas"
            )
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Erro ao editar ONG"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun editarNecessidade(necessidade: Necessidade): Result<GenericResponse> {
        return try {
            val response = api.editarNecessidade(
                id = necessidade.id,
                ongId = necessidade.ongId,
                titulo = necessidade.titulo,
                descricao = necessidade.descricao,
                tipoItem = necessidade.tipoItem,
                quantidade = necessidade.quantidade
            )
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Erro ao editar necessidade"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
