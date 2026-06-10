package com.igor.conectasolidario

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.igor.conectasolidario.adapter.AdminOngAdapter
import com.igor.conectasolidario.viewmodel.AdminViewModel

class AdminOngsActivity : AppCompatActivity() {

    private val viewModel: AdminViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_ongs)

        val bottomNav = findViewById<com.google.android.material.bottomnavigation.BottomNavigationView>(R.id.bottomNav)
        bottomNav.selectedItemId = R.id.nav_admin_ongs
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
        
        val fabCreateOng = findViewById<com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton>(R.id.fabCreateOng)
        fabCreateOng.setOnClickListener {
            startActivity(Intent(this, AdminCreateOngActivity::class.java))
        }

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewAdminOngs)
        recyclerView.layoutManager = LinearLayoutManager(this)

        viewModel.ongs.observe(this) { ongs ->
            recyclerView.adapter = AdminOngAdapter(ongs, onDelete = { ong ->
                // Confirm delete or just delete
                viewModel.excluirOng(ong.id)
            }, onEdit = { ong ->
                val intent = Intent(this, AdminCreateOngActivity::class.java).apply {
                    putExtra("ONG_ID", ong.id)
                    putExtra("ONG_NOME", ong.nome)
                    putExtra("ONG_CNPJ", ong.cnpj)
                    putExtra("ONG_CATEGORIA", ong.categoria)
                    putExtra("ONG_DESC", ong.descricao)
                    putExtra("ONG_TELEFONE", ong.telefone)
                    putExtra("ONG_EMAIL", ong.email)
                    putExtra("ONG_ENDERECO", ong.endereco)
                    putExtra("ONG_IMAGEM", ong.imagem)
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
            viewModel.fetchOngs(usuarioId)
        } else {
            viewModel.fetchOngs(null)
        }
    }
}
