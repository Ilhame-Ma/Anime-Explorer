package com.extra.opexplorer.ui.OP.fruit
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.extra.opexplorer.R
import com.extra.opexplorer.data.model.OP.Fruit
import com.extra.opexplorer.databinding.FragmentFavoritesBinding
import com.extra.opexplorer.ui.common.OP.FavoritesAdapter
import com.extra.opexplorer.ui.common.OP.FavoritesManager

class FavoritesFragment : Fragment() {

    private lateinit var binding: FragmentFavoritesBinding
    private lateinit var adapter: FavoritesAdapter
    private var favoriteFruits = mutableListOf<Fruit>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentFavoritesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        favoriteFruits = FavoritesManager.getFavorites(requireContext()).toMutableList()
        adapter = FavoritesAdapter(favoriteFruits) { fruit ->
            FavoritesManager.removeFavorite(requireContext(), fruit)
            favoriteFruits.remove(fruit)
            adapter.notifyDataSetChanged()
        }

        binding.btnOpenSearch.setOnClickListener {
            findNavController().navigate(R.id.action_favoritesFragment_to_fruitSearchFragment)
        }
        binding.swipeRefresh.setOnRefreshListener {
            favoriteFruits = FavoritesManager.getFavorites(requireContext()).toMutableList()
            adapter.updateList(favoriteFruits)

            binding.swipeRefresh.isRefreshing = false
        }



        binding.recycler.layoutManager = LinearLayoutManager(requireContext())
        binding.recycler.adapter = adapter

    }

}