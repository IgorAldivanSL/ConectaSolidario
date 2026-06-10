package com.igor.conectasolidario

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import com.igor.conectasolidario.api.RetrofitClient
import kotlinx.coroutines.launch

class AdminDashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_dashboard)

        val tvTotalDoacoes = findViewById<TextView>(R.id.tvTotalDoacoes)
        val tvTotalUsuarios = findViewById<TextView>(R.id.tvTotalUsuarios)
        val tvTotalOngs = findViewById<TextView>(R.id.tvTotalOngs)

        lifecycleScope.launch {
            try {
                val response = RetrofitClient.instance.getAdminStats()
                if (response.isSuccessful) {
                    val stats = response.body()
                    tvTotalDoacoes.text = stats?.doacoes?.toString() ?: "0"
                    tvTotalUsuarios.text = stats?.usuariosComuns?.toString() ?: "0"
                    tvTotalOngs.text = stats?.ongs?.toString() ?: "0"
                } else {
                    Toast.makeText(this@AdminDashboardActivity, "Erro ao carregar stats", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@AdminDashboardActivity, "Erro: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }

        // Find the cards and add listeners
        val cardOngs = findViewById<com.google.android.material.card.MaterialCardView>(R.id.cardManageOngs)
        val cardNeeds = findViewById<com.google.android.material.card.MaterialCardView>(R.id.cardManageNeeds)

        cardOngs.setOnClickListener {
            startActivity(android.content.Intent(this, AdminOngsActivity::class.java))
        }

        cardNeeds.setOnClickListener {
            startActivity(android.content.Intent(this, AdminNeedsActivity::class.java))
        }

        val bottomNav = findViewById<com.google.android.material.bottomnavigation.BottomNavigationView>(R.id.bottomNav)
        bottomNav.selectedItemId = R.id.nav_admin_dashboard
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(android.content.Intent(this, HomeActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_admin_ongs -> {
                    startActivity(android.content.Intent(this, AdminOngsActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_admin_needs -> {
                    startActivity(android.content.Intent(this, AdminNeedsActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_logout -> {
                    val sharedPref = getSharedPreferences("app_prefs", android.content.Context.MODE_PRIVATE)
                    with (sharedPref.edit()) {
                        clear()
                        apply()
                    }
                    startActivity(android.content.Intent(this, LoginActivity::class.java))
                    finish()
                    true
                }
                else -> false
            }
        }
    }
}
