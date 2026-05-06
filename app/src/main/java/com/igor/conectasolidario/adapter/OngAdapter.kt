package com.igor.conectasolidario.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.igor.conectasolidario.R
import com.igor.conectasolidario.model.Ong
import android.widget.TextView
import android.widget.ImageView
import android.view.View
import com.bumptech.glide.Glide

class OngAdapter(private val lista: List<Ong>) :
    RecyclerView.Adapter<OngAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nome: TextView = view.findViewById(R.id.txtNome)
        val descricao: TextView = view.findViewById(R.id.txtDescricao)
        val imagem: ImageView = view.findViewById(R.id.imgOng)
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

        Glide.with(holder.itemView.context)
            .load(ong.imagem)
            .into(holder.imagem)
    }

    override fun getItemCount() = lista.size
}