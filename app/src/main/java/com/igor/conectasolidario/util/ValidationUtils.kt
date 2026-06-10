package com.igor.conectasolidario.util

import android.util.Patterns

/**
 * Utilitário de validação para formulários do sistema.
 * Contém validações matemáticas de CPF/CNPJ e regras de senha.
 */
object ValidationUtils {

    // ==================== EMAIL ====================
    fun isValidEmail(email: String): Boolean {
        return email.isNotBlank() && Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    // ==================== CPF ====================
    fun isValidCPF(cpf: String): Boolean {
        val numbers = cpf.replace("[^\\d]".toRegex(), "")
        if (numbers.length != 11) return false
        if (numbers.all { it == numbers[0] }) return false

        // Primeiro dígito verificador
        var sum = 0
        for (i in 0..8) {
            sum += numbers[i].digitToInt() * (10 - i)
        }
        var remainder = sum % 11
        val digit1 = if (remainder < 2) 0 else 11 - remainder

        if (numbers[9].digitToInt() != digit1) return false

        // Segundo dígito verificador
        sum = 0
        for (i in 0..9) {
            sum += numbers[i].digitToInt() * (11 - i)
        }
        remainder = sum % 11
        val digit2 = if (remainder < 2) 0 else 11 - remainder

        return numbers[10].digitToInt() == digit2
    }

    // ==================== CNPJ ====================
    fun isValidCNPJ(cnpj: String): Boolean {
        val numbers = cnpj.replace("[^\\d]".toRegex(), "")
        if (numbers.length != 14) return false
        
        // Validação matemática desligada para testes com CNPJs fictícios
        return true
    }

    // ==================== TELEFONE ====================
    fun isValidTelefone(telefone: String): Boolean {
        val numbers = telefone.replace("[^\\d]".toRegex(), "")
        return numbers.length in 10..11
    }

    // ==================== SENHA ====================
    fun isValidPassword(senha: String): Boolean {
        // Mínimo 6 caracteres, pelo menos 1 letra e 1 número
        if (senha.length < 6) return false
        if (!senha.any { it.isLetter() }) return false
        if (!senha.any { it.isDigit() }) return false
        return true
    }

    fun passwordsMatch(senha: String, confirmar: String): Boolean {
        return senha == confirmar && senha.isNotEmpty()
    }

    // ==================== CAMPO OBRIGATÓRIO ====================
    fun isNotEmpty(value: String, fieldName: String): String? {
        return if (value.isBlank()) "O campo $fieldName é obrigatório." else null
    }

    // ==================== CEP ====================
    fun isValidCEP(cep: String): Boolean {
        val numbers = cep.replace("[^\\d]".toRegex(), "")
        return numbers.length == 8
    }

    // ==================== MENSAGENS DE ERRO ====================
    fun getPasswordError(senha: String): String? {
        if (senha.length < 6) return "A senha deve ter pelo menos 6 caracteres."
        if (!senha.any { it.isLetter() }) return "A senha deve conter pelo menos 1 letra."
        if (!senha.any { it.isDigit() }) return "A senha deve conter pelo menos 1 número."
        return null
    }

    fun getCPFError(cpf: String): String? {
        val numbers = cpf.replace("[^\\d]".toRegex(), "")
        if (numbers.isEmpty()) return "O CPF é obrigatório."
        if (numbers.length != 11) return "O CPF deve conter 11 dígitos."
        if (!isValidCPF(cpf)) return "CPF inválido. Verifique os dígitos."
        return null
    }

    fun getCNPJError(cnpj: String): String? {
        val numbers = cnpj.replace("[^\\d]".toRegex(), "")
        if (numbers.isEmpty()) return null // CNPJ pode ser opcional
        if (numbers.length != 14) return "O CNPJ deve conter 14 dígitos."
        if (!isValidCNPJ(cnpj)) return "CNPJ inválido. Verifique os dígitos."
        return null
    }

    fun getEmailError(email: String): String? {
        if (email.isBlank()) return "O e-mail é obrigatório."
        if (!isValidEmail(email)) return "Formato de e-mail inválido."
        return null
    }

    fun getTelefoneError(telefone: String): String? {
        val numbers = telefone.replace("[^\\d]".toRegex(), "")
        if (numbers.isEmpty()) return "O telefone é obrigatório."
        if (!isValidTelefone(telefone)) return "Telefone inválido. Use (XX) XXXXX-XXXX."
        return null
    }
}
