package com.example.gg.ui.inventory

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.gg.databinding.ItemInventoryBinding
import com.example.gg.domain.model.InventoryItem

class InventoryAdapter : RecyclerView.Adapter<InventoryAdapter.InventoryViewHolder>() {

    private var items = listOf<InventoryItem>()

    fun submitList(newItems: List<InventoryItem>) {
        items = newItems
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): InventoryViewHolder {
        val binding = ItemInventoryBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return InventoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: InventoryViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount() = items.size

    inner class InventoryViewHolder(
        private val binding: ItemInventoryBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: InventoryItem) {
            binding.tvItemName.text = item.name
            binding.tvCategory.text = item.category
            binding.tvQuantity.text = "${item.quantity} ${item.unit}"

            val color = when {
                item.quantity <= 10 -> 0xFFF44336.toInt()
                item.quantity <= 30 -> 0xFFFF9800.toInt()
                else -> 0xFF4CAF50.toInt()
            }
            binding.tvQuantity.setTextColor(color)
        }
    }
}
