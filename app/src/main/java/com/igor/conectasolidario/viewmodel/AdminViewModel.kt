package com.igor.conectasolidario.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.igor.conectasolidario.model.GenericResponse
import com.igor.conectasolidario.model.Necessidade
import com.igor.conectasolidario.model.Ong
import com.igor.conectasolidario.repository.OngRepository
import kotlinx.coroutines.launch

class AdminViewModel : ViewModel() {
    private val repository = OngRepository()

    private val _ongs = MutableLiveData<List<Ong>>()
    val ongs: LiveData<List<Ong>> = _ongs

    private val _necessidades = MutableLiveData<List<Necessidade>>()
    val necessidades: LiveData<List<Necessidade>> = _necessidades

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _actionResult = MutableLiveData<Result<GenericResponse>>()
    val actionResult: LiveData<Result<GenericResponse>> = _actionResult

    fun fetchOngs(usuarioId: Int? = null) {
        _isLoading.value = true
        viewModelScope.launch {
            val result = repository.listarOngs(usuarioId)
            result.onSuccess {
                _ongs.value = it
            }
            _isLoading.value = false
        }
    }

    fun fetchNecessidades(ongId: Int? = null, usuarioId: Int? = null) {
        _isLoading.value = true
        viewModelScope.launch {
            val result = repository.listarNecessidades(ongId, usuarioId)
            result.onSuccess {
                _necessidades.value = it
            }
            _isLoading.value = false
        }
    }

    fun criarOng(ong: Ong) {
        _isLoading.value = true
        viewModelScope.launch {
            _actionResult.value = repository.criarOng(ong)
            fetchOngs() // Atualizar a lista
        }
    }

    fun excluirOng(ongId: Int) {
        _isLoading.value = true
        viewModelScope.launch {
            _actionResult.value = repository.excluirOng(ongId)
            fetchOngs() // Atualizar a lista
        }
    }

    fun criarNecessidade(necessidade: Necessidade) {
        _isLoading.value = true
        viewModelScope.launch {
            _actionResult.value = repository.criarNecessidade(necessidade)
            fetchNecessidades() // Atualizar a lista
        }
    }

    fun excluirNecessidade(necessidadeId: Int) {
        _isLoading.value = true
        viewModelScope.launch {
            _actionResult.value = repository.excluirNecessidade(necessidadeId)
            fetchNecessidades() // Atualizar a lista
        }
    }

    fun editarOng(ong: Ong) {
        _isLoading.value = true
        viewModelScope.launch {
            _actionResult.value = repository.editarOng(ong)
            fetchOngs() // Atualizar a lista
        }
    }

    fun editarNecessidade(necessidade: Necessidade) {
        _isLoading.value = true
        viewModelScope.launch {
            _actionResult.value = repository.editarNecessidade(necessidade)
            fetchNecessidades() // Atualizar a lista
        }
    }
}
