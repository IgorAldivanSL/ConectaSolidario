package com.igor.conectasolidario.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.igor.conectasolidario.model.Ong
import com.igor.conectasolidario.repository.OngRepository
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {
    private val repository = OngRepository()

    private var allOngsList = emptyList<Ong>()

    private val _ongs = MutableLiveData<List<Ong>>()
    val ongs: LiveData<List<Ong>> = _ongs

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    fun fetchOngs() {
        _isLoading.value = true
        _error.value = null
        viewModelScope.launch {
            val result = repository.listarOngs()
            result.onSuccess {
                allOngsList = it
                _ongs.value = allOngsList
            }.onFailure {
                _error.value = it.message ?: "Erro desconhecido"
            }
            _isLoading.value = false
        }
    }

    fun filterByName(query: String) {
        if (query.isBlank()) {
            _ongs.value = allOngsList
        } else {
            _ongs.value = allOngsList.filter { ong ->
                ong.nome.contains(query, ignoreCase = true) ||
                ong.descricao.contains(query, ignoreCase = true)
            }
        }
    }
}
