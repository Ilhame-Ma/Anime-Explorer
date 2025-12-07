package com.extra.opexplorer.ui.common.OP

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.extra.opexplorer.data.model.OP.Fruit
import com.extra.opexplorer.databinding.ItemFruitBinding

class FavoritesAdapter(
    private var items: MutableList<Fruit>,
    private val onRemove: (Fruit) -> Unit
) : RecyclerView.Adapter<FavoritesAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemFruitBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(fruit: Fruit) {
            binding.name.text = fruit.name
            binding.type.text = fruit.type
            binding.description.text = fruit.description

            Glide.with(binding.image.context)
                .load(fruit.filename)
                .into(binding.image)

            binding.btnRemove.setOnClickListener {
                onRemove(fruit)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemFruitBinding.inflate(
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

    fun updateList(newList: List<Fruit>) {
        items.clear()
        items.addAll(newList)
        notifyDataSetChanged()
    }
}