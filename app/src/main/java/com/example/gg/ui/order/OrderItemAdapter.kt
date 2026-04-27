package com.example.gg.ui.order

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.gg.databinding.ItemOrderItemBinding
import com.example.gg.domain.model.OrderItem

class OrderItemAdapter(
    private val onQuantityChange: (orderItemId: Long, newQuantity: Int) -> Unit,
    private val onRemoveClick: (orderItemId: Long) -> Unit
) : RecyclerView.Adapter<OrderItemAdapter.OrderItemViewHolder>() {

    private var items = listOf<OrderItem>()

    fun submitList(newItems: List<OrderItem>) {
        items = newItems
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderItemViewHolder {
        val binding = ItemOrderItemBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return OrderItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: OrderItemViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount() = items.size

    inner class OrderItemViewHolder(
        private val binding: ItemOrderItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: OrderItem) {
            binding.tvOrderItemName.text = item.menuItemName
            binding.tvQuantity.text = item.quantity.toString()
            binding.tvSubtotal.text = String.format("%,.0f ₸", item.priceAtOrder * item.quantity)

            binding.btnMinus.setOnClickListener {
                onQuantityChange(item.id, item.quantity - 1)
            }
            binding.btnPlus.setOnClickListener {
                onQuantityChange(item.id, item.quantity + 1)
            }
            binding.btnRemove.setOnClickListener {
                onRemoveClick(item.id)
            }
        }
    }
}
