package com.example.gg.ui.tables

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.gg.R
import com.example.gg.databinding.ItemTableBinding
import com.example.gg.domain.model.RestaurantTable
import com.example.gg.domain.model.TableStatus
import java.util.concurrent.TimeUnit

class TableAdapter(
    private val onTableClick: (RestaurantTable) -> Unit
) : RecyclerView.Adapter<TableAdapter.TableViewHolder>() {

    private var tables = listOf<RestaurantTable>()

    fun submitList(newTables: List<RestaurantTable>) {
        tables = newTables
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TableViewHolder {
        val binding = ItemTableBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return TableViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TableViewHolder, position: Int) {
        holder.bind(tables[position])
    }

    override fun getItemCount() = tables.size

    inner class TableViewHolder(
        private val binding: ItemTableBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(table: RestaurantTable) {
            binding.tvTableName.text = table.name
            binding.tvCapacity.text = "${table.capacity} мест"

            when (table.status) {
                TableStatus.OPEN -> {
                    binding.tvStatus.text = "Свободно"
                    binding.tvStatus.setTextColor(
                        binding.root.context.getColor(R.color.status_open)
                    )
                    binding.cardTable.strokeColor = binding.root.context.getColor(
                        R.color.status_open
                    )
                    binding.tvTimeSpent.visibility = android.view.View.GONE
                }
                TableStatus.OCCUPIED -> {
                    binding.tvStatus.text = "Занято"
                    binding.tvStatus.setTextColor(
                        binding.root.context.getColor(R.color.status_occupied)
                    )
                    binding.cardTable.strokeColor = binding.root.context.getColor(
                        R.color.status_occupied
                    )
                    table.seatedAt?.let {
                        binding.tvTimeSpent.visibility = android.view.View.VISIBLE
                        binding.tvTimeSpent.text = formatElapsedTime(it)
                    }
                }
                TableStatus.CALLING_BILL -> {
                    binding.tvStatus.text = "Счёт!"
                    binding.tvStatus.setTextColor(
                        binding.root.context.getColor(R.color.status_calling_bill)
                    )
                    binding.cardTable.strokeColor = binding.root.context.getColor(
                        R.color.status_calling_bill
                    )
                    table.seatedAt?.let {
                        binding.tvTimeSpent.visibility = android.view.View.VISIBLE
                        binding.tvTimeSpent.text = formatElapsedTime(it)
                    }
                }
            }

            binding.root.setOnClickListener { onTableClick(table) }
        }

        private fun formatElapsedTime(startTime: Long): String {
            val elapsed = System.currentTimeMillis() - startTime
            val hours = TimeUnit.MILLISECONDS.toHours(elapsed)
            val minutes = TimeUnit.MILLISECONDS.toMinutes(elapsed) % 60
            return "${hours}ч ${minutes}м"
        }
    }
}
