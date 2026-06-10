package com.igor.conectasolidario

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class InstitucionalActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_institucional)

        val sharedPref = getSharedPreferences("app_prefs", android.content.Context.MODE_PRIVATE)
        val usuarioTipo = sharedPref.getString("usuarioTipo", "comum") ?: "comum"

        val bottomNav = findViewById<com.google.android.material.bottomnavigation.BottomNavigationView>(R.id.bottomNav)
        if (usuarioTipo == "comum") {
            bottomNav.menu.clear()
            bottomNav.inflateMenu(R.menu.menu_comum_bottom)
            bottomNav.selectedItemId = R.id.nav_sobre
            
            bottomNav.setOnItemSelectedListener { item ->
                when (item.itemId) {
                    R.id.nav_home -> {
                        startActivity(Intent(this, HomeActivity::class.java))
                        finish()
                        true
                    }
                    R.id.nav_sobre -> true
                    R.id.nav_admin_settings -> {
                        android.widget.Toast.makeText(this, "Configurações em breve", android.widget.Toast.LENGTH_SHORT).show()
                        true
                    }
                    R.id.nav_logout -> {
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
        } else {
            bottomNav.menu.clear()
            bottomNav.inflateMenu(R.menu.menu_admin_bottom)
            bottomNav.selectedItemId = R.id.nav_home // No specific tab for Institucional on Admin menu, fallback to home or just unselected. Let's let it not highlight anything specific.
            bottomNav.menu.setGroupCheckable(0, false, true) // Disable highlighting
            
            bottomNav.setOnItemSelectedListener { item ->
                when (item.itemId) {
                    R.id.nav_home -> {
                        startActivity(Intent(this, HomeActivity::class.java))
                        finish()
                        true
                    }
                    R.id.nav_admin_dashboard -> {
                        if (usuarioTipo == "ong") {
                            startActivity(Intent(this, OngDashboardActivity::class.java))
                        } else {
                            startActivity(Intent(this, AdminDashboardActivity::class.java))
                        }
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
}