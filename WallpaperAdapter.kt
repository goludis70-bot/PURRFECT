package com.purrfect.theme.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.purrfect.theme.data.CatWallpaper
import com.purrfect.theme.databinding.ItemWallpaperBinding

class WallpaperAdapter(
    private val items: List<CatWallpaper>,
    private val onSelect: (CatWallpaper) -> Unit
) : RecyclerView.Adapter<WallpaperAdapter.VH>() {

    inner class VH(val binding: ItemWallpaperBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemWallpaperBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.binding.ivWallpaperThumb.setImageResource(item.drawableRes)
        holder.binding.tvWallpaperName.text = item.name
        holder.binding.tvWallpaperRole.text = item.roleLabel
        holder.binding.root.setOnClickListener { onSelect(item) }
    }

    override fun getItemCount(): Int = items.size
}
