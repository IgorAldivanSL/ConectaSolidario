package com.igor.conectasolidario

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.igor.conectasolidario.viewmodel.AuthViewModel

class LoginActivity : AppCompatActivity() {

    private lateinit var emailEditText: EditText
    private lateinit var passwordEditText: EditText
    private lateinit var loginButton: Button
    
    // We instantiate the ViewModel via by viewModels() delegation
    private val authViewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        emailEditText = findViewById(R.id.emailEditText)
        passwordEditText = findViewById(R.id.passwordEditText)
        loginButton = findViewById(R.id.loginButton)

        setupObservers()

        loginButton.setOnClickListener {
            val email = emailEditText.text.toString().trim()
            val senha = passwordEditText.text.toString().trim()

            // Validação de email
            val emailError = com.igor.conectasolidario.util.ValidationUtils.getEmailError(email)
            if (emailError != null) {
                emailEditText.error = emailError
                emailEditText.requestFocus()
                return@setOnClickListener
            }

            // Validação de senha
            if (senha.isEmpty()) {
                passwordEditText.error = "A senha é obrigatória."
                passwordEditText.requestFocus()
                return@setOnClickListener
            }

            authViewModel.login(email, senha, isAdmin = false)
        }
        
        val tvCreateAccount = findViewById<TextView>(R.id.tvCreateAccount)
        tvCreateAccount?.setOnClickListener {
            val intent = Intent(this, CadastroActivity::class.java)
            startActivity(intent)
        }

        val tvAdminLogin = findViewById<TextView>(R.id.tvAdminLogin)
        tvAdminLogin?.setOnClickListener {
            val intent = Intent(this, LoginAdminActivity::class.java)
            startActivity(intent)
        }
    }

    private fun setupObservers() {
        authViewModel.isLoading.observe(this) { isLoading ->
            loginButton.isEnabled = !isLoading
            loginButton.text = if (isLoading) "Entrando..." else "Entrar"
        }

        authViewModel.loginResult.observe(this) { result ->
            result.onSuccess { usuario ->
                if (usuario != null) {
                    val sharedPref = getSharedPreferences("app_prefs", android.content.Context.MODE_PRIVATE)
                    with (sharedPref.edit()) {
                        putInt("usuarioId", usuario.usuarioId)
                        putString("usuarioTipo", usuario.usuarioTipo ?: "comum")
                        apply()
                    }

                    Toast.makeText(this, "Bem-vindo, ${usuario.usuarioNome}", Toast.LENGTH_SHORT).show()
                    
                    val intent = when(usuario.usuarioTipo) {
                        "admin" -> Intent(this, AdminDashboardActivity::class.java)
                        "ong" -> Intent(this, OngDashboardActivity::class.java)
                        else -> Intent(this, HomeActivity::class.java).apply {
                            putExtra("nome", usuario.usuarioNome)
                            putExtra("email", usuario.usuarioEmail)
                        }
                    }
                    startActivity(intent)
                    finish()
                }
            }.onFailure { error ->
                Toast.makeText(this, error.message, Toast.LENGTH_SHORT).show()
            }
        }
    }
}