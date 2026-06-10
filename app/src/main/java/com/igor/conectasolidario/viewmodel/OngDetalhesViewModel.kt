package com.igor.conectasolidario.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.igor.conectasolidario.model.Necessidade
import com.igor.conectasolidario.repository.OngRepository
import kotlinx.coroutines.launch

class OngDetalhesViewModel : ViewModel() {
    private val repository = OngRepository()

    private val _necessidades = MutableLiveData<List<Necessidade>>()
    val necessidades: LiveData<List<Necessidade>> = _necessidades

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    fun fetchNecessidades(ongId: Int) {
        _isLoading.value = true
        _error.value = null
        viewModelScope.launch {
            val result = repository.listarNecessidades(ongId)
            result.onSuccess {
                _necessidades.value = it
            }.onFailure {
                _error.value = it.message ?: "Erro desconhecido"
            }
            _isLoading.value = false
        }
    }
}
