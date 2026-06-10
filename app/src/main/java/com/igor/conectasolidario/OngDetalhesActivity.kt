package com.igor.conectasolidario

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.igor.conectasolidario.adapter.NecessidadeAdapter
import com.igor.conectasolidario.viewmodel.OngDetalhesViewModel

class OngDetalhesActivity : AppCompatActivity() {

    private val viewModel: OngDetalhesViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ong_detalhes)

        val ivBack = findViewById<ImageView>(R.id.ivBack)
        ivBack.setOnClickListener {
            finish()
        }

        // Recuperar dados da intent
        val ongId = intent.getIntExtra("ONG_ID", -1)
        val ongNome = intent.getStringExtra("ONG_NOME")
        val ongCnpj = intent.getStringExtra("ONG_CNPJ")
        val ongDesc = intent.getStringExtra("ONG_DESC")
        val ongEndereco = intent.getStringExtra("ONG_ENDERECO")
        val ongTelefone = intent.getStringExtra("ONG_TELEFONE")
        val ongEmail = intent.getStringExtra("ONG_EMAIL")
        val ongImagem = intent.getStringExtra("ONG_IMAGEM")
        val ongCategoria = intent.getStringExtra("ONG_CATEGORIA")

        // Preencher a UI
        findViewById<TextView>(R.id.tvOngTitle).text = ongNome
        findViewById<TextView>(R.id.tvOngDescription).text = ongDesc
        findViewById<TextView>(R.id.tvOngAddress).text = ongEndereco
        findViewById<TextView>(R.id.tvOngPhone).text = ongTelefone
        findViewById<TextView>(R.id.tvOngEmail).text = ongEmail
        findViewById<TextView>(R.id.tvOngCategory).text = ongCategoria ?: "Todas"
        
        // CNPJ
        val cardCnpj = findViewById<com.google.android.material.card.MaterialCardView>(R.id.cardCnpj)
        val tvOngCnpj = findViewById<TextView>(R.id.tvOngCnpj)
        if (!ongCnpj.isNullOrEmpty()) {
            cardCnpj.visibility = android.view.View.VISIBLE
            tvOngCnpj.text = ongCnpj
        }
        
        val ivOngCover = findViewById<ImageView>(R.id.ivOngCover)
        if (!ongImagem.isNullOrEmpty()) {
            Glide.with(this).load(ongImagem).into(ivOngCover)
        }

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewNeeds)
        recyclerView.layoutManager = LinearLayoutManager(this)

        setupObservers(recyclerView)

        if (ongId != -1) {
            viewModel.fetchNecessidades(ongId)
        }

        val sharedPref = getSharedPreferences("app_prefs", android.content.Context.MODE_PRIVATE)
        val usuarioTipo = sharedPref.getString("usuarioTipo", "comum") ?: "comum"

        val bottomNav = findViewById<com.google.android.material.bottomnavigation.BottomNavigationView>(R.id.bottomNav)
        if (usuarioTipo == "comum") {
            bottomNav.menu.clear()
            bottomNav.inflateMenu(R.menu.menu_comum_bottom)
            bottomNav.selectedItemId = R.id.nav_home
            bottomNav.menu.setGroupCheckable(0, false, true)
            
            bottomNav.setOnItemSelectedListener { item ->
                when (item.itemId) {
                    R.id.nav_home -> {
                        startActivity(android.content.Intent(this, HomeActivity::class.java))
                        finish()
                        true
                    }
                    R.id.nav_sobre -> {
                        startActivity(android.content.Intent(this, InstitucionalActivity::class.java))
                        finish()
                        true
                    }
                    R.id.nav_admin_settings -> {
                        android.widget.Toast.makeText(this, "Configurações em breve", android.widget.Toast.LENGTH_SHORT).show()
                        true
                    }
                    R.id.nav_logout -> {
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
        } else {
            bottomNav.menu.clear()
            bottomNav.inflateMenu(R.menu.menu_admin_bottom)
            bottomNav.selectedItemId = R.id.nav_home
            bottomNav.menu.setGroupCheckable(0, false, true)
            
            bottomNav.setOnItemSelectedListener { item ->
                when (item.itemId) {
                    R.id.nav_home -> {
                        startActivity(android.content.Intent(this, HomeActivity::class.java))
                        finish()
                        true
                    }
                    R.id.nav_admin_dashboard -> {
                        if (usuarioTipo == "ong") {
                            startActivity(android.content.Intent(this, OngDashboardActivity::class.java))
                        } else {
                            startActivity(android.content.Intent(this, AdminDashboardActivity::class.java))
                        }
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

    private fun setupObservers(recyclerView: RecyclerView) {
        viewModel.isLoading.observe(this) { isLoading ->
            if (isLoading) {
                Toast.makeText(this, "Carregando necessidades...", Toast.LENGTH_SHORT).show()
            }
        }

        viewModel.necessidades.observe(this) { necessidades ->
            if (necessidades.isNotEmpty()) {
                recyclerView.adapter = NecessidadeAdapter(necessidades) {
                    val doacaoIntent = android.content.Intent(this, DoacaoPixActivity::class.java)
                    doacaoIntent.putExtra("ONG_NOME", findViewById<TextView>(R.id.tvOngTitle).text.toString())
                    doacaoIntent.putExtra("CHAVE_PIX", findViewById<TextView>(R.id.tvOngEmail).text.toString())
                    doacaoIntent.putExtra("ONG_ID", intent.getIntExtra("ONG_ID", -1))
                    startActivity(doacaoIntent)
                }
            } else {
                Toast.makeText(this, "Nenhuma necessidade cadastrada", Toast.LENGTH_SHORT).show()
            }
        }

        viewModel.error.observe(this) { errorMessage ->
            if (errorMessage != null) {
                Toast.makeText(this, "Erro: $errorMessage", Toast.LENGTH_LONG).show()
            }
        }
    }
}
