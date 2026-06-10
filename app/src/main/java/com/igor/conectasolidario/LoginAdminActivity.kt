package com.igor.conectasolidario

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.igor.conectasolidario.viewmodel.AuthViewModel

class LoginAdminActivity : AppCompatActivity() {

    private val authViewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login_admin)

        val email = findViewById<EditText>(R.id.emailAdmin)
        val senha = findViewById<EditText>(R.id.senhaAdmin)
        val btnLogin = findViewById<Button>(R.id.btnLoginAdmin)

        setupObservers(btnLogin)

        btnLogin.setOnClickListener {
            val emailTexto = email.text.toString().trim()
            val senhaTexto = senha.text.toString().trim()

            if (emailTexto.isEmpty() || senhaTexto.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            authViewModel.login(emailTexto, senhaTexto, isAdmin = true)
        }
    }

    private fun setupObservers(btnLogin: Button) {
        authViewModel.isLoading.observe(this) { isLoading ->
            btnLogin.isEnabled = !isLoading
            btnLogin.text = if (isLoading) "Verificando..." else "Entrar como Admin →"
        }

        authViewModel.loginResult.observe(this) { result ->
            result.onSuccess { user ->
                if (user != null) {
                    val sharedPref = getSharedPreferences("app_prefs", android.content.Context.MODE_PRIVATE)
                    with (sharedPref.edit()) {
                        putInt("usuarioId", user.usuarioId)
                        putString("usuarioTipo", user.usuarioTipo ?: "admin")
                        apply()
                    }

                    Toast.makeText(this, "Login Admin OK", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this, AdminDashboardActivity::class.java))
                    finish()
                }
            }.onFailure { error ->
                Toast.makeText(this, error.message, Toast.LENGTH_SHORT).show()
            }
        }
    }
}
