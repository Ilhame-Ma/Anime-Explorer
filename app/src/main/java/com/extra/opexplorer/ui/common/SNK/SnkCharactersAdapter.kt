/*import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.extra.opexplorer.databinding.ItemSnkCharacterBinding

package com.extra.opexplorer.ui.SNK.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.extra.opexplorer.data.model.SNK.Char.Result
import com.extra.opexplorer.databinding.ItemSnkCharacterBinding

class SnkCharactersAdapter :
    RecyclerView.Adapter<SnkCharactersAdapter.ViewHolder>() {

    private var list = emptyList<Result>()

    fun submitList(newList: List<Result>) {
        list = newList
        notifyDataSetChanged()
    }

    inner class ViewHolder(val binding: ItemSnkCharacterBinding)
        : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemSnkCharacterBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        holder.binding.txtName.text = item.name
    }

    override fun getItemCount(): Int = list.size
}
package com.extra.opexplorer.ui.SNK.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.extra.opexplorer.data.model.SNK.Char.Result
import com.extra.opexplorer.databinding.ItemSnkCharacterBinding

class SnkCharactersAdapter :
    RecyclerView.Adapter<SnkCharactersAdapter.ViewHolder>() {

    private var list = emptyList<Result>()

    fun submitList(newList: List<Result>) {
        list = newList
        notifyDataSetChanged()
    }

    inner class ViewHolder(val binding: ItemSnkCharacterBinding)
        : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemSnkCharacterBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]

        holder.binding.txtName.text = item.name

        holder.binding.txtOccupation.text = item.occupation

        Glide.with(holder.itemView.context)
            .load(item.img)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_report_image)
            .into(holder.binding.imgCharacter)
    }

    override fun getItemCount(): Int = list.size
}*/

package com.extra.opexplorer.ui.common.SNK

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.extra.opexplorer.data.model.SNK.Char.Result
import com.extra.opexplorer.databinding.ItemSnkCharacterBinding

class SnkCharactersAdapter(
    private val onItemClick: (Result) -> Unit
) : RecyclerView.Adapter<SnkCharactersAdapter.ViewHolder>() {

    private var list = emptyList<Result>()

    fun submitList(newList: List<Result>) {
        list = newList
        notifyDataSetChanged()
    }

    inner class ViewHolder(val binding: ItemSnkCharacterBinding)
        : RecyclerView.ViewHolder(binding.root) {

        fun bind(character: Result) {
            binding.txtName.text = character.name
            binding.txtOccupation.text = character.occupation

            Glide.with(binding.root.context)
                .load(character.img)
                .into(binding.imgCharacter)

            binding.root.setOnClickListener {
                onItemClick(character)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemSnkCharacterBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(list[position])
    }

    override fun getItemCount(): Int = list.size
}