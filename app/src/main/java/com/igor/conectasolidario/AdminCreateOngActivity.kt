package com.igor.conectasolidario

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.igor.conectasolidario.model.Ong
import com.igor.conectasolidario.util.MaskUtils
import com.igor.conectasolidario.util.ValidationUtils
import com.igor.conectasolidario.viewmodel.AdminViewModel

class AdminCreateOngActivity : AppCompatActivity() {

    private val viewModel: AdminViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_create_ong)

        val btnBack = findViewById<android.widget.LinearLayout>(R.id.btnBack)
        btnBack.setOnClickListener {
            finish()
        }

        val etNome = findViewById<EditText>(R.id.etNomeOng)
        val etCnpj = findViewById<EditText>(R.id.etCnpjOng)
        val etCategoria = findViewById<EditText>(R.id.etCategoriaOng)
        val etDescricao = findViewById<EditText>(R.id.etDescricaoOng)
        val etTelefone = findViewById<EditText>(R.id.etTelefoneOng)
        val etEmail = findViewById<EditText>(R.id.etEmailOng)
        val etEndereco = findViewById<EditText>(R.id.etEnderecoOng)
        val etImagem = findViewById<EditText>(R.id.etImagemOng)
        val btnSalvar = findViewById<Button>(R.id.btnSalvarOng)

        // Aplicar máscaras
        etCnpj.addTextChangedListener(MaskUtils.mask(MaskUtils.CNPJ_MASK, etCnpj))
        etTelefone.addTextChangedListener(MaskUtils.mask(MaskUtils.TELEFONE_MASK, etTelefone))

        val isEdit = intent.getIntExtra("ONG_ID", 0) > 0
        if (isEdit) {
            etNome.setText(intent.getStringExtra("ONG_NOME"))
            etCnpj.setText(intent.getStringExtra("ONG_CNPJ"))
            etCategoria.setText(intent.getStringExtra("ONG_CATEGORIA"))
            etDescricao.setText(intent.getStringExtra("ONG_DESC"))
            etTelefone.setText(intent.getStringExtra("ONG_TELEFONE"))
            etEmail.setText(intent.getStringExtra("ONG_EMAIL"))
            etEndereco.setText(intent.getStringExtra("ONG_ENDERECO"))
            etImagem.setText(intent.getStringExtra("ONG_IMAGEM"))
            btnSalvar.text = "Salvar Alterações"
        }

        btnSalvar.setOnClickListener {
            val nome = etNome.text.toString().trim()
            val cnpj = etCnpj.text.toString().trim()
            val categoria = etCategoria.text.toString().trim()
            val descricao = etDescricao.text.toString().trim()
            val telefone = etTelefone.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val endereco = etEndereco.text.toString().trim()
            val imagem = etImagem.text.toString().trim()

            // Validações
            if (nome.isEmpty()) {
                etNome.error = "O nome da ONG é obrigatório."
                etNome.requestFocus()
                return@setOnClickListener
            }

            val cnpjError = ValidationUtils.getCNPJError(cnpj)
            if (cnpjError != null) {
                etCnpj.error = cnpjError
                etCnpj.requestFocus()
                return@setOnClickListener
            }

            if (email.isNotEmpty()) {
                val emailError = ValidationUtils.getEmailError(email)
                if (emailError != null) {
                    etEmail.error = emailError
                    etEmail.requestFocus()
                    return@setOnClickListener
                }
            }

            if (telefone.isNotEmpty() && !ValidationUtils.isValidTelefone(telefone)) {
                etTelefone.error = "Telefone inválido. Use (XX) XXXXX-XXXX."
                etTelefone.requestFocus()
                return@setOnClickListener
            }

            val sharedPref = getSharedPreferences("app_prefs", android.content.Context.MODE_PRIVATE)
            val usuarioTipo = sharedPref.getString("usuarioTipo", "comum")
            val usuarioId = sharedPref.getInt("usuarioId", 0)

            val novaOng = Ong(
                id = if (isEdit) intent.getIntExtra("ONG_ID", 0) else 0,
                nome = nome,
                cnpj = MaskUtils.unmask(cnpj),
                descricao = descricao,
                telefone = telefone,
                email = email,
                endereco = endereco,
                imagem = imagem,
                categoria = categoria,
                usuarioId = if (usuarioTipo == "ong") usuarioId else null
            )
            if (isEdit) {
                viewModel.editarOng(novaOng)
            } else {
                viewModel.criarOng(novaOng)
            }
        }

        viewModel.actionResult.observe(this) { result ->
            result.onSuccess {
                Toast.makeText(this, "ONG salva com sucesso!", Toast.LENGTH_SHORT).show()
                finish() // Voltar pra tela anterior
            }.onFailure {
                Toast.makeText(this, "Erro: ${it.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
