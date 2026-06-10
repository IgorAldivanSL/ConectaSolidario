package com.igor.conectasolidario

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.igor.conectasolidario.adapter.AdminNeedAdapter
import com.igor.conectasolidario.viewmodel.AdminViewModel

class AdminNeedsActivity : AppCompatActivity() {

    private val viewModel: AdminViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_needs)

        val bottomNav = findViewById<com.google.android.material.bottomnavigation.BottomNavigationView>(R.id.bottomNav)
        bottomNav.selectedItemId = R.id.nav_admin_needs
        bottomNav.setOnItemSelectedListener { item ->
            val sharedPref = getSharedPreferences("app_prefs", android.content.Context.MODE_PRIVATE)
            val usuarioTipo = sharedPref.getString("usuarioTipo", "comum")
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

        val fabCreateNeed = findViewById<com.google.android.material.floatingactionbutton.FloatingActionButton>(R.id.fabAddNeed)
        fabCreateNeed.setOnClickListener {
            startActivity(Intent(this, AdminCreateNeedActivity::class.java))
        }

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewAdminNeeds)
        recyclerView.layoutManager = LinearLayoutManager(this)

        viewModel.necessidades.observe(this) { necessidades ->
            recyclerView.adapter = AdminNeedAdapter(necessidades, onDelete = { necessidade ->
                viewModel.excluirNecessidade(necessidade.id)
            }, onEdit = { necessidade ->
                val intent = Intent(this, AdminCreateNeedActivity::class.java).apply {
                    putExtra("NEED_ID", necessidade.id)
                    putExtra("NEED_ONG_ID", necessidade.ongId)
                    putExtra("NEED_TITULO", necessidade.titulo)
                    putExtra("NEED_DESC", necessidade.descricao)
                    putExtra("NEED_TIPO", necessidade.tipoItem)
                    putExtra("NEED_QTD", necessidade.quantidade)
                }
                startActivity(intent)
            })
        }

        viewModel.actionResult.observe(this) { result ->
            result.onSuccess { response ->
                Toast.makeText(this, response.mensagem, Toast.LENGTH_SHORT).show()
            }.onFailure {
                Toast.makeText(this, "Erro: ${it.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onResume() {
        super.onResume()
        val sharedPref = getSharedPreferences("app_prefs", android.content.Context.MODE_PRIVATE)
        val usuarioTipo = sharedPref.getString("usuarioTipo", "comum")
        val usuarioId = sharedPref.getInt("usuarioId", 0)

        if (usuarioTipo == "ong") {
            viewModel.fetchNecessidades(null, usuarioId)
        } else {
            viewModel.fetchNecessidades(null, null)
        }
    }
}
