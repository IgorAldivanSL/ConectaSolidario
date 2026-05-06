package com.igor.conectasolidario

import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.navigation.NavigationView
import com.igor.conectasolidario.adapter.OngAdapter
import com.igor.conectasolidario.api.ApiService
import com.igor.conectasolidario.model.Ong
import retrofit2.*
import retrofit2.converter.gson.GsonConverterFactory
import android.content.Intent

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_home)


        // RecyclerView
        val recycler = findViewById<RecyclerView>(R.id.recyclerViewOngs)
        recycler.layoutManager = LinearLayoutManager(this)

        // Drawer
        val drawerLayout = findViewById<DrawerLayout>(R.id.drawerLayout)
        val navigationView = findViewById<NavigationView>(R.id.navigationView)
        val btnMenu = findViewById<ImageView>(R.id.imgMenu)

        // Abrir menu
        btnMenu.setOnClickListener {
            drawerLayout.openDrawer(GravityCompat.START)
        }

        // Clique nos itens do menu
        navigationView.setNavigationItemSelectedListener { item ->
            when (item.itemId) {

                R.id.nav_home -> {
                    // já está aqui
                }

                R.id.nav_ongs -> {
                    Toast.makeText(this, "Lista de ONGs", Toast.LENGTH_SHORT).show()
                }

                R.id.nav_sobre -> {
                    val intent = Intent(this, InstitucionalActivity::class.java)
                    startActivity(intent)
                }

                R.id.nav_logout -> {
                    val intent = Intent(this, LoginActivity::class.java)
                    startActivity(intent)
                    finish()
                }
            }

            drawerLayout.closeDrawers()
            true
        }

        carregarOngs(recycler)
    }

    private fun carregarOngs(recycler: RecyclerView) {

        val retrofit = Retrofit.Builder()
            .baseUrl("http://10.0.2.2/conecta/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val api = retrofit.create(ApiService::class.java)

        api.listarOngs().enqueue(object : Callback<List<Ong>> {

            override fun onResponse(
                call: Call<List<Ong>>,
                response: Response<List<Ong>>
            ) {

                if (response.isSuccessful) {

                    val lista = response.body()

                    if (!lista.isNullOrEmpty()) {
                        recycler.adapter = OngAdapter(lista)
                    } else {
                        Toast.makeText(
                            this@HomeActivity,
                            "Nenhuma ONG encontrada",
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                } else {
                    Toast.makeText(
                        this@HomeActivity,
                        "Erro: ${response.code()}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            override fun onFailure(call: Call<List<Ong>>, t: Throwable) {
                Toast.makeText(
                    this@HomeActivity,
                    "Erro conexão: ${t.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        })
    }
}