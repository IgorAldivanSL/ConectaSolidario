package com.igor.conectasolidario

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class DoacaoPixActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_doacao_pix)

        val ivBack = findViewById<ImageView>(R.id.ivBack)
        ivBack.setOnClickListener {
            finish()
        }

        val ongNome = intent.getStringExtra("ONG_NOME") ?: "ONG Solidária"
        val chavePix = intent.getStringExtra("CHAVE_PIX") ?: "contato@conecta.org"
        val valorSugerido = intent.getStringExtra("VALOR_SUGERIDO") ?: "R$ 25,00"

        findViewById<TextView>(R.id.tvOngNamePix).text = ongNome
        findViewById<TextView>(R.id.tvPixKey).text = chavePix
        findViewById<TextView>(R.id.tvSuggestedValue).text = valorSugerido

        val btnCopyPix = findViewById<LinearLayout>(R.id.btnCopyPix)
        btnCopyPix.setOnClickListener {
            val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val clip = ClipData.newPlainText("Chave PIX", chavePix)
            clipboard.setPrimaryClip(clip)
            Toast.makeText(this, "Chave PIX copiada!", Toast.LENGTH_SHORT).show()
        }

        val ongId = intent.getIntExtra("ONG_ID", -1)

        val btnDone = findViewById<Button>(R.id.btnDone)
        btnDone.setOnClickListener {
            if (ongId != -1) {
                val sharedPref = getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
                val usuarioId = sharedPref.getInt("usuarioId", 0)

                lifecycleScope.launch {
                    try {
                        val response = com.igor.conectasolidario.api.RetrofitClient.instance.registrarDoacao(ongId, if (usuarioId > 0) usuarioId else null)
                        if (response.isSuccessful) {
                            Toast.makeText(this@DoacaoPixActivity, "Obrigado pela sua doação!", Toast.LENGTH_SHORT).show()
                            finish()
                        } else {
                            Toast.makeText(this@DoacaoPixActivity, "Obrigado pela doação! (Aviso: Não registrada)", Toast.LENGTH_SHORT).show()
                            finish()
                        }
                    } catch (e: Exception) {
                        Toast.makeText(this@DoacaoPixActivity, "Obrigado pela doação!", Toast.LENGTH_SHORT).show()
                        finish()
                    }
                }
            } else {
                Toast.makeText(this, "Obrigado pela sua doação!", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}
