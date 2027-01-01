package com.purrfect.theme.launcher

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.purrfect.theme.data.CatLauncherApp
import com.purrfect.theme.databinding.ItemCatLauncherAppBinding

class CatLauncherAdapter(
    private val onClick: (CatLauncherApp) -> Unit
) : RecyclerView.Adapter<CatLauncherAdapter.VH>() {
    private var items: List<CatLauncherApp> = emptyList()

    fun submitList(newItems: List<CatLauncherApp>) {
        items = newItems
        notifyDataSetChanged()
    }

    inner class VH(val binding: ItemCatLauncherAppBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemCatLauncherAppBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        if (item.icon != null) {
            holder.binding.ivAppIcon.setImageDrawable(item.icon)
        } else {
            holder.binding.ivAppIcon.setImageResource(item.iconRes)
        }
        holder.binding.tvAppLabel.text = item.label
        holder.binding.root.setOnClickListener { onClick(item) }
    }

    override fun getItemCount(): Int = items.size
}
