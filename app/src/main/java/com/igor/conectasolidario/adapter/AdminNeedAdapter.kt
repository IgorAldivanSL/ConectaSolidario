package com.igor.conectasolidario.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.igor.conectasolidario.R
import com.igor.conectasolidario.model.Necessidade

class AdminNeedAdapter(
    private val lista: List<Necessidade>,
    private val onDelete: (Necessidade) -> Unit,
    private val onEdit: (Necessidade) -> Unit
) : RecyclerView.Adapter<AdminNeedAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val titulo: TextView = view.findViewById(R.id.tvCategory)
        val ongName: TextView = view.findViewById(R.id.tvOngName)
        val quantidade: TextView = view.findViewById(R.id.tvQuantity)
        val btnEdit: ImageView = view.findViewById(R.id.btnEdit)
        val btnDelete: ImageView = view.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_admin_need, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val necessidade = lista[position]

        holder.titulo.text = necessidade.tipoItem ?: "Desconhecido"
        holder.ongName.text = necessidade.titulo
        holder.quantidade.text = "${necessidade.quantidade ?: 0} Unidades"

        holder.btnEdit.setOnClickListener {
            onEdit(necessidade)
        }

        holder.btnDelete.setOnClickListener {
            onDelete(necessidade)
        }
    }

    override fun getItemCount() = lista.size
}
