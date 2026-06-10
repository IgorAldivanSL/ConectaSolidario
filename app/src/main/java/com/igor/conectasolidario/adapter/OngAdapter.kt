package com.igor.conectasolidario.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.igor.conectasolidario.OngDetalhesActivity
import com.igor.conectasolidario.R
import com.igor.conectasolidario.model.Ong

class OngAdapter(private val lista: List<Ong>) :
    RecyclerView.Adapter<OngAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nome: TextView = view.findViewById(R.id.tvOngName)
        val descricao: TextView = view.findViewById(R.id.tvOngDescription)
        val imagem: ImageView = view.findViewById(R.id.ivOngImage)
        val btnSupport: android.widget.Button = view.findViewById(R.id.btnSupport)
        val categoria: TextView = view.findViewById(R.id.tvOngCategory)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_ong, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val ong = lista[position]

        holder.nome.text = ong.nome
        holder.descricao.text = ong.descricao
        holder.categoria.text = ong.categoria ?: "Todas"

        if (!ong.imagem.isNullOrEmpty()) {
            Glide.with(holder.itemView.context)
                .load(ong.imagem)
                .into(holder.imagem)
        }

        val clickListener = View.OnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, OngDetalhesActivity::class.java).apply {
                putExtra("ONG_ID", ong.id)
                putExtra("ONG_NOME", ong.nome)
                putExtra("ONG_CNPJ", ong.cnpj ?: "")
                putExtra("ONG_DESC", ong.descricao)
                putExtra("ONG_ENDERECO", ong.endereco ?: "")
                putExtra("ONG_TELEFONE", ong.telefone ?: "")
                putExtra("ONG_EMAIL", ong.email ?: "")
                putExtra("ONG_IMAGEM", ong.imagem ?: "")
                putExtra("ONG_CATEGORIA", ong.categoria ?: "Todas")
            }
            context.startActivity(intent)
        }

        holder.itemView.setOnClickListener(clickListener)
        holder.btnSupport.setOnClickListener(clickListener)
    }

    override fun getItemCount() = lista.size
}