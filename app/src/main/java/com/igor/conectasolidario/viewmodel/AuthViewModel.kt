package com.igor.conectasolidario.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.igor.conectasolidario.LoginResponse
import com.igor.conectasolidario.repository.AuthRepository
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {
    private val repository = AuthRepository()

    private val _loginResult = MutableLiveData<Result<LoginResponse?>>()
    val loginResult: LiveData<Result<LoginResponse?>> = _loginResult

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _registerResult = MutableLiveData<Result<com.igor.conectasolidario.model.GenericResponse>>()
    val registerResult: LiveData<Result<com.igor.conectasolidario.model.GenericResponse>> = _registerResult

    fun login(usuario: String, senha: String, isAdmin: Boolean = false) {
        _isLoading.value = true
        viewModelScope.launch {
            val result = if (isAdmin) {
                repository.loginAdmin(usuario, senha)
            } else {
                repository.login(usuario, senha)
            }
            _loginResult.value = result
            _isLoading.value = false
        }
    }

    fun registrar(nome: String, cpf: String, email: String, telefone: String, senha: String, tipo: String) {
        _isLoading.value = true
        viewModelScope.launch {
            val result = repository.registrar(nome, cpf, email, telefone, senha, tipo)
            _registerResult.value = result
            _isLoading.value = false
        }
    }
}
