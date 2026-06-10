package com.igor.conectasolidario

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.igor.conectasolidario.model.Necessidade
import com.igor.conectasolidario.model.Ong
import com.igor.conectasolidario.viewmodel.AdminViewModel

class AdminCreateNeedActivity : AppCompatActivity() {

    private val viewModel: AdminViewModel by viewModels()
    private var ongsList: List<Ong> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_create_need)

        val btnBack = findViewById<android.widget.LinearLayout>(R.id.btnBack)
        btnBack.setOnClickListener {
            finish()
        }

        val spOng = findViewById<Spinner>(R.id.spOng)
        val spTipoItem = findViewById<Spinner>(R.id.spTipoItem)
        val etTitulo = findViewById<EditText>(R.id.etTituloNeed)
        val etDescricao = findViewById<EditText>(R.id.etDescricaoNeed)
        val etQuantidade = findViewById<EditText>(R.id.etQuantidade)
        val btnSalvar = findViewById<Button>(R.id.btnSalvarNecessidade)

        val isEdit = intent.getIntExtra("NEED_ID", 0) > 0
        if (isEdit) {
            etTitulo.setText(intent.getStringExtra("NEED_TITULO"))
            etDescricao.setText(intent.getStringExtra("NEED_DESC"))
            etQuantidade.setText(intent.getIntExtra("NEED_QTD", 0).toString())
            btnSalvar.text = "Salvar Alterações"
        }

        // Setup Spinner Tipo Item
        val tipos = arrayOf("Cestas Básicas", "Roupas", "Brinquedos", "Voluntários", "Dinheiro")
        spTipoItem.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, tipos)
        if (isEdit) {
            val tipoEdit = intent.getStringExtra("NEED_TIPO") ?: ""
            val idx = tipos.indexOf(tipoEdit)
            if (idx >= 0) spTipoItem.setSelection(idx)
        }

        // Fetch ONGs para popular o Spinner
        viewModel.ongs.observe(this) { ongs ->
            ongsList = ongs
            val ongNames = ongs.map { it.nome }
            spOng.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, ongNames)
            if (isEdit) {
                val ongIdEdit = intent.getIntExtra("NEED_ONG_ID", 0)
                val idx = ongs.indexOfFirst { it.id == ongIdEdit }
                if (idx >= 0) spOng.setSelection(idx)
            }
        }
        viewModel.fetchOngs()

        btnSalvar.setOnClickListener {
            val titulo = etTitulo.text.toString()
            val descricao = etDescricao.text.toString()
            val quantidadeStr = etQuantidade.text.toString()
            val tipoSelecionado = spTipoItem.selectedItem?.toString() ?: ""
            val positionOng = spOng.selectedItemPosition

            if (titulo.isNotEmpty() && positionOng >= 0) {
                val ongSelecionada = ongsList[positionOng]
                val quantidade = quantidadeStr.toIntOrNull() ?: 0

                val novaNecessidade = Necessidade(
                    id = if (isEdit) intent.getIntExtra("NEED_ID", 0) else 0,
                    ongId = ongSelecionada.id,
                    titulo = titulo,
                    descricao = descricao,
                    tipoItem = tipoSelecionado,
                    quantidade = quantidade
                )
                if (isEdit) {
                    viewModel.editarNecessidade(novaNecessidade)
                } else {
                    viewModel.criarNecessidade(novaNecessidade)
                }
            } else {
                Toast.makeText(this, "Preencha o título e selecione uma ONG", Toast.LENGTH_SHORT).show()
            }
        }

        viewModel.actionResult.observe(this) { result ->
            result.onSuccess {
                Toast.makeText(this, "Necessidade salva com sucesso!", Toast.LENGTH_SHORT).show()
                finish()
            }.onFailure {
                Toast.makeText(this, "Erro: ${it.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
