package com.igor.conectasolidario

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class InstitucionalActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_institucional)

        val btnOngs = findViewById<Button>(R.id.btnOngs)

        btnOngs.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }
    }
}