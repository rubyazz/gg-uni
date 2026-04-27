package com.example.gg.ui.schedule

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.gg.R
import com.example.gg.databinding.ItemScheduleBinding
import com.example.gg.domain.model.ScheduleEntry

class ScheduleAdapter : RecyclerView.Adapter<ScheduleAdapter.ScheduleViewHolder>() {

    private var entries = listOf<ScheduleEntry>()

    fun submitList(newEntries: List<ScheduleEntry>) {
        entries = newEntries
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ScheduleViewHolder {
        val binding = ItemScheduleBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ScheduleViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ScheduleViewHolder, position: Int) {
        holder.bind(entries[position])
    }

    override fun getItemCount() = entries.size

    inner class ScheduleViewHolder(
        private val binding: ItemScheduleBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(entry: ScheduleEntry) {
            binding.tvDate.text = entry.date
            binding.tvRole.text = entry.role

            if (entry.role == "Выходной") {
                binding.tvShiftTime.visibility = View.GONE
                binding.tvRole.setTextColor(binding.root.context.getColor(R.color.status_calling_bill))
            } else {
                binding.tvShiftTime.visibility = View.VISIBLE
                binding.tvShiftTime.text = "${entry.shiftStart} - ${entry.shiftEnd}"
                binding.tvRole.setTextColor(binding.root.context.getColor(R.color.status_open))
            }
        }
    }
}
