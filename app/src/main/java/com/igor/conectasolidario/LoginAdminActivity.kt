package com.igor.conectasolidario

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.igor.conectasolidario.api.ApiService
import com.igor.conectasolidario.LoginResponse

class LoginAdminActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login_admin)

        val email = findViewById<EditText>(R.id.emailAdmin)
        val senha = findViewById<EditText>(R.id.senhaAdmin)
        val btnLogin = findViewById<Button>(R.id.btnLoginAdmin)

        val retrofit = Retrofit.Builder()
            .baseUrl("http://10.0.2.2/conecta/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val api = retrofit.create(ApiService::class.java)

        btnLogin.setOnClickListener {

            val emailTexto = email.text.toString()
            val senhaTexto = senha.text.toString()

            if (emailTexto.isEmpty() || senhaTexto.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            api.loginAdmin(emailTexto, senhaTexto)
                .enqueue(object : Callback<LoginResponse> {

                    override fun onResponse(
                        call: Call<LoginResponse>,
                        response: Response<LoginResponse>
                    ) {

                        val user = response.body()

                        if (response.isSuccessful && user != null) {

                            Toast.makeText(
                                this@LoginAdminActivity,
                                "Login Admin OK",
                                Toast.LENGTH_SHORT
                            ).show()

                            startActivity(
                                Intent(this@LoginAdminActivity, HomeActivity::class.java)
                            )
                            finish()

                        } else {
                            Toast.makeText(
                                this@LoginAdminActivity,
                                "Acesso negado",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }

                    override fun onFailure(call: Call<LoginResponse>, t: Throwable) {
                        Toast.makeText(
                            this@LoginAdminActivity,
                            "Erro: ${t.message}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                })
        }
    }
}