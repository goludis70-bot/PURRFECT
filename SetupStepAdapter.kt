package com.purrfect.theme.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.purrfect.theme.data.SetupStep
import com.purrfect.theme.databinding.ItemSetupStepBinding

class SetupStepAdapter(
    private val items: List<SetupStep>,
    private val onAction: (SetupStep) -> Unit
) : RecyclerView.Adapter<SetupStepAdapter.VH>() {

    inner class VH(val binding: ItemSetupStepBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemSetupStepBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.binding.tvStepNumber.text = item.number.toString()
        holder.binding.tvStepTitle.text = item.title
        holder.binding.tvStepDesc.text = item.description
        holder.binding.btnStepAction.text = item.actionLabel
        holder.binding.btnStepAction.setOnClickListener { onAction(item) }
    }

    override fun getItemCount(): Int = items.size
}
