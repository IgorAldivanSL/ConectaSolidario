package com.igor.conectasolidario

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.android.material.card.MaterialCardView
import com.igor.conectasolidario.api.RetrofitClient
import kotlinx.coroutines.launch

class OngDashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ong_dashboard)

        val sharedPref = getSharedPreferences("app_prefs", android.content.Context.MODE_PRIVATE)
        val usuarioId = sharedPref.getInt("usuarioId", 0)

        val tvVoluntarios = findViewById<TextView>(R.id.tvVoluntariosDoadores)
        val tvNecessidades = findViewById<TextView>(R.id.tvNecessidadesCadastradas)

        lifecycleScope.launch {
            try {
                val response = RetrofitClient.instance.getOngStats(usuarioId)
                if (response.isSuccessful) {
                    val stats = response.body()
                    tvVoluntarios.text = stats?.voluntariosDoadores?.toString() ?: "0"
                    tvNecessidades.text = stats?.necessidades?.toString() ?: "0"
                } else {
                    Toast.makeText(this@OngDashboardActivity, "Erro ao carregar stats", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@OngDashboardActivity, "Erro: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }

        val cardManageOngs = findViewById<MaterialCardView>(R.id.cardManageOngs)
        cardManageOngs.setOnClickListener {
            startActivity(Intent(this, AdminOngsActivity::class.java))
        }

        val cardManageNeeds = findViewById<MaterialCardView>(R.id.cardManageNeeds)
        cardManageNeeds.setOnClickListener {
            startActivity(Intent(this, AdminNeedsActivity::class.java))
        }

        val bottomNav = findViewById<com.google.android.material.bottomnavigation.BottomNavigationView>(R.id.bottomNav)
        bottomNav.selectedItemId = R.id.nav_admin_dashboard
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, HomeActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_admin_ongs -> {
                    startActivity(Intent(this, AdminOngsActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_admin_needs -> {
                    startActivity(Intent(this, AdminNeedsActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_logout -> {
                    val sharedPref = getSharedPreferences("app_prefs", android.content.Context.MODE_PRIVATE)
                    with (sharedPref.edit()) {
                        clear()
                        apply()
                    }
                    startActivity(Intent(this, LoginActivity::class.java))
                    finish()
                    true
                }
                else -> false
            }
        }
    }
}
