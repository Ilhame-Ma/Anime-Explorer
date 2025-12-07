package com.extra.opexplorer.ui.OP.characters

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.Navigation.findNavController
import com.bumptech.glide.Glide
import com.extra.opexplorer.R
import com.extra.opexplorer.databinding.FragmentCharacterDetailBinding
import com.extra.opexplorer.viewmodel.OP.CharacterDetailViewModel
import com.extra.opexplorer.ui.common.OP.FavoritesManager

class CharacterDetailFragment : Fragment() {

    private lateinit var binding: FragmentCharacterDetailBinding
    private val viewModel: CharacterDetailViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentCharacterDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val id = arguments?.getInt("id") ?: 1
        viewModel.loadCharacter(id)

        viewModel.character.observe(viewLifecycleOwner) { c ->

            binding.name.text = c.name
            binding.job.text = c.job
            binding.bounty.text = c.bounty

            val fruit = c.fruit

            if (fruit != null) {

                binding.fruitName.text = fruit.name

                Glide.with(requireContext())
                    .load(fruit.filename)
                    .into(binding.fruitImage)

                binding.fruitName.setOnClickListener {
                    val b = Bundle().apply { putInt("fruitId", fruit.id) }
                    findNavController(view).navigate(R.id.fruitDetailFragment, b)
                }

                binding.addToFav.visibility = View.VISIBLE
                binding.addToFav.setOnClickListener {
                    FavoritesManager.addFavorite(requireContext(), fruit)
                    Toast.makeText(requireContext(), "Added to favorites", Toast.LENGTH_SHORT).show()
                }

            } else {
                binding.fruitName.text = "No Devil Fruit"
                binding.fruitImage.setImageResource(R.drawable.no_fruit) // placeholder opcional
                binding.addToFav.visibility = View.GONE
            }

            binding.btnBack.setOnClickListener {
                requireActivity().onBackPressedDispatcher.onBackPressed()
            }

        }

        viewModel.loading.observe(viewLifecycleOwner) { loading ->
            binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        }
    }
}
