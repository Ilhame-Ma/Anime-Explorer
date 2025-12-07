package com.extra.opexplorer.ui.OP.fruit

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import com.bumptech.glide.Glide
import com.extra.opexplorer.databinding.FragmentFruitDetailBinding
import com.extra.opexplorer.viewmodel.OP.FruitDetailViewModel

class FruitDetailFragment : Fragment() {

    private lateinit var binding: FragmentFruitDetailBinding
    private val viewModel: FruitDetailViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentFruitDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val id = arguments?.getInt("fruitId") ?: 1
        viewModel.loadFruit(id)

        viewModel.fruit.observe(viewLifecycleOwner) { f ->

            binding.name.text = f.name
            binding.type.text = f.type
            binding.description.text = f.description

            Glide.with(requireContext())
                .load(f.filename)
                .into(binding.image)
        }
    }
}
