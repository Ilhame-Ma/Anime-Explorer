package com.extra.opexplorer.ui.common.OP

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.extra.opexplorer.data.model.OP.Fruit
import com.extra.opexplorer.databinding.ItemFruitBinding

class FruitsAdapter(
    private val items: List<Fruit>,
    private val onClick: (Fruit) -> Unit
) : RecyclerView.Adapter<FruitsAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemFruitBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Fruit) {
            binding.name.text = item.name
            binding.type.text = item.type

            Glide.with(binding.root.context)
                .load("https://api.api-onepiece.com/images/fruits/${item.filename}")
                .into(binding.image)

            binding.root.setOnClickListener { onClick(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemFruitBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun getItemCount() = items.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position])
    }
}