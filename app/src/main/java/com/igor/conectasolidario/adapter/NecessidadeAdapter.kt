package com.igor.conectasolidario.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.igor.conectasolidario.R
import com.igor.conectasolidario.model.Necessidade

class NecessidadeAdapter(
    private val lista: List<Necessidade>,
    private val onDonateClick: ((Necessidade) -> Unit)? = null
) : RecyclerView.Adapter<NecessidadeAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val titulo: TextView = view.findViewById(R.id.tvNeedTitle)
        val descricao: TextView = view.findViewById(R.id.tvNeedDescription)
        val quantidade: TextView = view.findViewById(R.id.tvNeedQuantity)
        val btnDonate: Button = view.findViewById(R.id.btnDonate)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_necessidade, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val necessidade = lista[position]

        holder.titulo.text = necessidade.titulo
        holder.descricao.text = necessidade.descricao ?: ""
        holder.quantidade.text = "${necessidade.quantidade ?: 0} unidades de ${necessidade.tipoItem ?: "itens"}"

        holder.btnDonate.setOnClickListener {
            onDonateClick?.invoke(necessidade)
        }
    }

    override fun getItemCount() = lista.size
}
