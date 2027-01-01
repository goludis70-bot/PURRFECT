package com.purrfect.theme.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.purrfect.theme.data.CatIconItem
import com.purrfect.theme.databinding.ItemIconPackBinding

class IconPackAdapter(
    private val items: List<CatIconItem>,
    private val onClick: (CatIconItem) -> Unit
) : RecyclerView.Adapter<IconPackAdapter.VH>() {

    inner class VH(val binding: ItemIconPackBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemIconPackBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.binding.ivCatIcon.setImageResource(item.drawableRes)
        holder.binding.tvIconLabel.text = item.appName
        holder.binding.root.setOnClickListener { onClick(item) }
    }

    override fun getItemCount(): Int = items.size
}
