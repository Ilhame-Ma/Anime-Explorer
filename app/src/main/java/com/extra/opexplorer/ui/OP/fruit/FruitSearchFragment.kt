package com.extra.opexplorer.ui.OP.fruit

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.extra.opexplorer.data.model.OP.Fruit
import com.extra.opexplorer.data.repository.OnePieceRepository
import com.extra.opexplorer.databinding.FragmentFruitSearchBinding
import com.extra.opexplorer.ui.common.OP.FavoritesManager
import androidx.core.widget.addTextChangedListener
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.RecyclerView
import com.extra.opexplorer.ui.common.OP.FruitSearchAdapter
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class FruitSearchFragment : Fragment() {

    private lateinit var binding: FragmentFruitSearchBinding
    private val repository = OnePieceRepository()

    private var allFruits = emptyList<Fruit>()
    private var filtered = emptyList<Fruit>()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentFruitSearchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        binding.recyclerSearch.layoutManager = LinearLayoutManager(requireContext())

        val swipeToFavorite = object : ItemTouchHelper.SimpleCallback(
            0,
            ItemTouchHelper.RIGHT
        ) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean {
                return false
            }

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val fruit = filtered[viewHolder.adapterPosition]

                if (!FavoritesManager.isFavorite(requireContext(), fruit)) {
                    FavoritesManager.addFavorite(requireContext(), fruit)
                    Toast.makeText(requireContext(), "${fruit.name} añadido a favoritos", Toast.LENGTH_SHORT).show()
                }

                findNavController().popBackStack()

                binding.recyclerSearch.adapter?.notifyItemChanged(viewHolder.adapterPosition)

            }
        }

        ItemTouchHelper(swipeToFavorite).attachToRecyclerView(binding.recyclerSearch)
        loadFruits()

        binding.inputSearch.addTextChangedListener {
            filter(it.toString())
        }
    }

    private fun loadFruits() {
        CoroutineScope(Dispatchers.IO).launch {
            allFruits = repository.getFruits()
            filtered = allFruits

            requireActivity().runOnUiThread {
                updateAdapter()
            }
        }
    }

    private fun filter(query: String) {
        filtered = allFruits.filter {
            it.name.contains(query, ignoreCase = true)
        }
        updateAdapter()
    }

    private fun updateAdapter() {
        binding.recyclerSearch.adapter = FruitSearchAdapter(
            filtered,
            isFavorite = { FavoritesManager.isFavorite(requireContext(), it) },
            onToggleFavorite = { fruit ->

                if (FavoritesManager.isFavorite(requireContext(), fruit)) {
                    FavoritesManager.removeFavorite(requireContext(), fruit)
                } else {
                    FavoritesManager.addFavorite(requireContext(), fruit)
                }
            }
        )
    }
}



