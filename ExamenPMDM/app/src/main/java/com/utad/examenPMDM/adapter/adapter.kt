package com.utad.examenPMDM.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.utad.examenPMDM.databinding.PaisConcretoBinding
import com.utad.examenPMDM.model.Pais
import com.utad.examenPMDM.view.PaisDetalleActivity

class Adapter : ListAdapter<Pais, Adapter.PaisViewHolder>(PaisDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PaisViewHolder {
        val binding = PaisConcretoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PaisViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PaisViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class PaisViewHolder(private val binding: PaisConcretoBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(pais: Pais) {
            binding.apply {
                paisTextView.text = pais.poblacion
                Glide.with(root.context).load(pais.bandera).into(imagenImageView)


                root.setOnClickListener {
                    val intent = Intent(root.context, PaisDetalleActivity::class.java).apply {
                        putExtra("PAIS_ID", pais.bandera)
                    }
                    root.context.startActivity(intent)
                }
            }
        }
    }
}

class PaisDiffCallback : DiffUtil.ItemCallback<Pais>() {
    override fun areItemsTheSame(oldItem: Pais, newItem: Pais) = oldItem.capital == newItem.capital
    override fun areContentsTheSame(oldItem: Pais, newItem: Pais) = oldItem == newItem
}