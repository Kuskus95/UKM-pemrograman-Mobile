package com.example.myapplicationukm

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplicationukm.model.UKM

class UKMAdapter(
    private val ukmList: List<UKM>,
    private val onItemClick: (UKM) -> Unit // ✅ Tambahin lambda click listener di sini
) : RecyclerView.Adapter<UKMAdapter.UKMViewHolder>() {

    class UKMViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageView: ImageView = itemView.findViewById(R.id.imageView)
        val textName: TextView = itemView.findViewById(R.id.textName)
        val textDesc: TextView = itemView.findViewById(R.id.textDesc)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UKMViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_ukm, parent, false)
        return UKMViewHolder(view)
    }

    override fun onBindViewHolder(holder: UKMViewHolder, position: Int) {
        val ukm = ukmList[position]
        holder.imageView.setImageResource(ukm.imageResId)
        holder.textName.text = ukm.name
        holder.textDesc.text = ukm.description

        holder.itemView.setOnClickListener {
            onItemClick(ukm) // ✅ panggil lambda klik
        }
    }

    override fun getItemCount(): Int = ukmList.size
}
