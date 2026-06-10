package com.igor.conectasolidario.adapter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.igor.conectasolidario.R
import com.igor.conectasolidario.model.Ong

class AdminOngAdapter(
    private val lista: List<Ong>,
    private val onDelete: (Ong) -> Unit,
    private val onEdit: (Ong) -> Unit
) : RecyclerView.Adapter<AdminOngAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nome: TextView = view.findViewById(R.id.tvOngName)
        val categoria: TextView = view.findViewById(R.id.tvOngCategory)
        val imagem: ImageView = view.findViewById(R.id.ivOngLogo)
        val btnEdit: ImageView = view.findViewById(R.id.btnEdit)
        val btnDelete: ImageView = view.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_admin_ong, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val ong = lista[position]

        holder.nome.text = ong.nome
        holder.categoria.text = ong.categoria ?: "Sem categoria"

        if (!ong.imagem.isNullOrEmpty()) {
            Glide.with(holder.itemView.context)
                .load(ong.imagem)
                .into(holder.imagem)
        }

        holder.btnEdit.setOnClickListener {
            onEdit(ong)
        }

        holder.btnDelete.setOnClickListener {
            onDelete(ong)
        }
    }

    override fun getItemCount() = lista.size
}
