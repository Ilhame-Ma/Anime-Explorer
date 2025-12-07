package com.extra.opexplorer.ui.common.SNK

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.extra.opexplorer.data.model.SNK.Loc.ResultLoc
import com.extra.opexplorer.databinding.ItemLocationBinding

class SnkLocationsAdapter(
    private val OnItemClick: (ResultLoc) -> Unit
) : RecyclerView.Adapter<SnkLocationsAdapter.ViewHolder>(){

    private var list = emptyList<ResultLoc>()

    fun submitList(newList: List<ResultLoc>) {
        list = newList
        notifyDataSetChanged()
    }

    inner class ViewHolder(val binding: ItemLocationBinding)
        : RecyclerView.ViewHolder(binding.root){
            fun bind(loc: ResultLoc){
                binding.txtName.text= loc.name
                binding.txtReg.text= loc.region

                Glide.with(binding.root.context)
                    .load(loc.img)
                    .into(binding.imgLoc)

                binding.root.setOnClickListener {
                    OnItemClick(loc)
                }
            }
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemLocationBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun getItemCount():  Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(list[position])
    }

}
