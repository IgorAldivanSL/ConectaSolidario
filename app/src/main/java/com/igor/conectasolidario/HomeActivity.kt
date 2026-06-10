package com.igor.conectasolidario

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.igor.conectasolidario.adapter.OngAdapter
import com.igor.conectasolidario.viewmodel.HomeViewModel

class HomeActivity : AppCompatActivity() {

    private val homeViewModel: HomeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

        // RecyclerView
        val recycler = findViewById<RecyclerView>(R.id.recyclerViewOngs)
        recycler.layoutManager = LinearLayoutManager(this)

        // Search Bar
        val etSearch = findViewById<EditText>(R.id.etSearch)
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                homeViewModel.filterByName(s.toString())
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        // Setup Bottom Nav Menu Based on User Type
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)
        
        val sharedPref = getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
        val usuarioTipo = sharedPref.getString("usuarioTipo", "comum") ?: "comum"

        if (usuarioTipo == "comum") {
            bottomNav.menu.clear()
            bottomNav.inflateMenu(R.menu.menu_comum_bottom)
            
            bottomNav.setOnItemSelectedListener { item ->
                when (item.itemId) {
                    R.id.nav_home -> true
                    R.id.nav_sobre -> {
                        startActivity(Intent(this, InstitucionalActivity::class.java))
                        true
                    }
                    R.id.nav_admin_settings -> {
                        Toast.makeText(this, "Configurações em breve", Toast.LENGTH_SHORT).show()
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
            bottomNav.selectedItemId = R.id.nav_home
            
            bottomNav.setOnItemSelectedListener { item ->
                when (item.itemId) {
                    R.id.nav_home -> true
                    R.id.nav_admin_dashboard -> {
                        if (usuarioTipo == "admin") {
                            startActivity(Intent(this, AdminDashboardActivity::class.java))
                        } else {
                            startActivity(Intent(this, OngDashboardActivity::class.java))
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

        setupObservers(recycler)
        homeViewModel.fetchOngs()
    }

    private fun setupObservers(recycler: RecyclerView) {
        homeViewModel.isLoading.observe(this) { isLoading ->
            if (isLoading) {
                // Here we could show a ProgressBar if added to the layout
            }
        }

        homeViewModel.ongs.observe(this) { ongs ->
            if (ongs.isNotEmpty()) {
                recycler.adapter = OngAdapter(ongs)
            } else {
                recycler.adapter = OngAdapter(emptyList())
                Toast.makeText(this, "Nenhuma ONG encontrada", Toast.LENGTH_SHORT).show()
            }
        }

        homeViewModel.error.observe(this) { errorMessage ->
            if (errorMessage != null) {
                Toast.makeText(this, "Erro: $errorMessage", Toast.LENGTH_LONG).show()
            }
        }
    }
}