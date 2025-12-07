package com.extra.opexplorer.ui.common.SNK

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.extra.opexplorer.data.model.SNK.Titans.ResultTit
import com.extra.opexplorer.databinding.ItemTitanBinding

class SnkTitansAdapter(
    private val onClickItem: (ResultTit) -> Unit
) : RecyclerView.Adapter<SnkTitansAdapter.ViewHolder>(){

    private var list = emptyList<ResultTit>()

    fun submitList(newList: List<ResultTit>) {
        list = newList
        notifyDataSetChanged()
    }
    inner class ViewHolder(val binding: ItemTitanBinding)
        : RecyclerView.ViewHolder(binding.root){
        fun bind(tit: ResultTit){
            binding.txtName.text= tit.name
            binding.txtAll.text= tit.allegiance

            Glide.with(binding.root.context)
                .load(tit.img)
                .into(binding.imgTit)

            binding.root.setOnClickListener {
                onClickItem(tit)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemTitanBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(list[position])
    }
}
