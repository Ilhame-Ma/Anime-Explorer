package com.extra.opexplorer.ui.common.OP

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.extra.opexplorer.data.model.OP.CrewItem
import com.extra.opexplorer.databinding.ItemCrewBinding

class CrewsAdapter (
    private val items: List<CrewItem>,
    private val onClick: (CrewItem) -> Unit
) : RecyclerView.Adapter<CrewsAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemCrewBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: CrewItem) {
            binding.name.text = item.name
            binding.status.text = item.status

            binding.root.setOnClickListener {
                onClick(item)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemCrewBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun getItemCount() = items.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position])
    }
}