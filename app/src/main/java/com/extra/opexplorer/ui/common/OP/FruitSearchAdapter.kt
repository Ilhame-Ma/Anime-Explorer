/*package com.extra.opexplorer.ui.OP.fruit

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.extra.opexplorer.data.model.OP.Fruit
import com.extra.opexplorer.databinding.ItemFruitSearchBinding

class FruitSearchAdapter(
    private val items: List<Fruit>,
    private val isFavorite: (Fruit) -> Boolean,
    private val onToggleFavorite: (Fruit) -> Unit
) : RecyclerView.Adapter<FruitSearchAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemFruitSearchBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(fruit: Fruit) {

            binding.name.text = fruit.name
            binding.type.text = fruit.type

            Glide.with(binding.image.context)
                .load(fruit.filename)
                .into(binding.image)

            binding.btnToggleFavorite.text =
                if (isFavorite(fruit)) "Eliminar"
                else "Añadir"

            binding.btnToggleFavorite.setOnClickListener {
                onToggleFavorite(fruit)
                notifyItemChanged(adapterPosition)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemFruitSearchBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount() = items.size
}*/

package com.extra.opexplorer.ui.common.OP

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.extra.opexplorer.data.model.OP.Fruit
import com.extra.opexplorer.databinding.ItemFruitSearchBinding

class FruitSearchAdapter(
    private val fruits: List<Fruit>,
    private val isFavorite: (Fruit) -> Boolean,
    private val onToggleFavorite: (Fruit) -> Unit
) : RecyclerView.Adapter<FruitSearchAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemFruitSearchBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(fruit: Fruit) {

            binding.name.text = fruit.name
            binding.type.text = fruit.type

            Glide.with(binding.imgFruit.context)
                .load(fruit.filename)
                .into(binding.imgFruit)

            val fav = isFavorite(fruit)

            binding.btnToggleFavorite.text = if (fav) "Quitar" else "Añadir"

            binding.btnToggleFavorite.setOnClickListener {
                onToggleFavorite(fruit)
                notifyItemChanged(adapterPosition)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemFruitSearchBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun getItemCount() = fruits.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(fruits[position])
    }
}

