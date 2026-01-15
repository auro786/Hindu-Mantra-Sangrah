package com.hindumantras.sangrah

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MantraAdapter(
    private val mantras: List<Mantra>,
    private val onItemClick: (Int) -> Unit
) : RecyclerView.Adapter<MantraAdapter.MantraViewHolder>() {

    class MantraViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val icon: TextView = view.findViewById(R.id.tvMantraIcon)
        val title: TextView = view.findViewById(R.id.tvMantraTitle)
        val preview: TextView = view.findViewById(R.id.tvMantraPreview)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MantraViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_mantra, parent, false)
        return MantraViewHolder(view)
    }

    override fun onBindViewHolder(holder: MantraViewHolder, position: Int) {
        val mantra = mantras[position]
        holder.icon.text = mantra.deityIcon
        holder.title.text = mantra.title
        holder.preview.text = mantra.hinglishText

        holder.itemView.setOnClickListener {
            onItemClick(mantra.id)
        }
    }

    override fun getItemCount() = mantras.size
}
