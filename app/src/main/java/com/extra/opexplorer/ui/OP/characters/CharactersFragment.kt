package com.extra.opexplorer.ui.OP.characters

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.navigation.Navigation.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.extra.opexplorer.R
import com.extra.opexplorer.databinding.FragmentCharactersBinding
import com.extra.opexplorer.viewmodel.OP.CharactersViewModel
import com.extra.opexplorer.ui.common.OP.CharactersAdapter

class CharactersFragment : Fragment() {
    private lateinit var binding: FragmentCharactersBinding
    private val viewModel: CharactersViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentCharactersBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        binding.recycler.layoutManager = LinearLayoutManager(requireContext())

        viewModel.characters.observe(viewLifecycleOwner) { list ->

            val adapter = CharactersAdapter(list) { item ->
                val bundle = Bundle().apply {
                    putInt("id", item.id)
                }
                findNavController(view).navigate(R.id.characterDetailFragment, bundle)
            }

            binding.recycler.adapter = adapter
        }

        viewModel.loading.observe(viewLifecycleOwner) { isLoading ->
            binding.progress.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        viewModel.loadCharacters()
    }

}
