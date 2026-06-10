package com.igor.conectasolidario

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.igor.conectasolidario.util.MaskUtils
import com.igor.conectasolidario.util.ValidationUtils
import com.igor.conectasolidario.viewmodel.AuthViewModel

class CadastroActivity : AppCompatActivity() {

    private val viewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cadastro)

        val tvBackLogin = findViewById<TextView>(R.id.tvBackLogin)
        tvBackLogin.setOnClickListener {
            finish() // Retorna para a tela de login
        }

        val nameEditText = findViewById<EditText>(R.id.nameEditText)
        val emailEditText = findViewById<EditText>(R.id.emailEditText)
        val cpfEditText = findViewById<EditText>(R.id.cpfEditText)
        val phoneEditText = findViewById<EditText>(R.id.phoneEditText)
        val passwordEditText = findViewById<EditText>(R.id.passwordEditText)
        val confirmPasswordEditText = findViewById<EditText>(R.id.confirmPasswordEditText)
        val rbVoluntario = findViewById<RadioButton>(R.id.rbVoluntario)
        val btnCadastrar = findViewById<Button>(R.id.btnCadastrar)

        // Aplicar máscaras
        cpfEditText.addTextChangedListener(MaskUtils.mask(MaskUtils.CPF_MASK, cpfEditText))
        phoneEditText.addTextChangedListener(MaskUtils.mask(MaskUtils.TELEFONE_MASK, phoneEditText))

        btnCadastrar.setOnClickListener {
            val nome = nameEditText.text.toString().trim()
            val email = emailEditText.text.toString().trim()
            val cpf = cpfEditText.text.toString().trim()
            val telefone = phoneEditText.text.toString().trim()
            val senha = passwordEditText.text.toString()
            val confirmSenha = confirmPasswordEditText.text.toString()
            val tipo = if (rbVoluntario.isChecked) "comum" else "ong"

            // Validação: Nome obrigatório
            val nomeError = ValidationUtils.isNotEmpty(nome, "Nome")
            if (nomeError != null) {
                nameEditText.error = nomeError
                nameEditText.requestFocus()
                return@setOnClickListener
            }

            // Validação: Email
            val emailError = ValidationUtils.getEmailError(email)
            if (emailError != null) {
                emailEditText.error = emailError
                emailEditText.requestFocus()
                return@setOnClickListener
            }

            // Validação: CPF
            val cpfError = ValidationUtils.getCPFError(cpf)
            if (cpfError != null) {
                cpfEditText.error = cpfError
                cpfEditText.requestFocus()
                return@setOnClickListener
            }

            // Validação: Telefone
            val telefoneError = ValidationUtils.getTelefoneError(telefone)
            if (telefoneError != null) {
                phoneEditText.error = telefoneError
                phoneEditText.requestFocus()
                return@setOnClickListener
            }

            // Validação: Senha
            val senhaError = ValidationUtils.getPasswordError(senha)
            if (senhaError != null) {
                passwordEditText.error = senhaError
                passwordEditText.requestFocus()
                return@setOnClickListener
            }

            // Validação: Confirmação de senha
            if (!ValidationUtils.passwordsMatch(senha, confirmSenha)) {
                confirmPasswordEditText.error = "As senhas não coincidem."
                confirmPasswordEditText.requestFocus()
                return@setOnClickListener
            }

            // Termos
            val cbTerms = findViewById<android.widget.CheckBox>(R.id.cbTerms)
            if (!cbTerms.isChecked) {
                Toast.makeText(this, "Você deve aceitar os termos de serviço.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            viewModel.registrar(nome, MaskUtils.unmask(cpf), email, MaskUtils.unmask(telefone), senha, tipo)
        }

        viewModel.registerResult.observe(this) { result ->
            result.onSuccess {
                Toast.makeText(this, "Cadastro realizado com sucesso!", Toast.LENGTH_SHORT).show()
                finish()
            }.onFailure { error ->
                Toast.makeText(this, error.message ?: "Erro ao cadastrar", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
