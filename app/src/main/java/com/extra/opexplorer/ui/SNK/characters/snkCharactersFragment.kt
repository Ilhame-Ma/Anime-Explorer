package com.extra.opexplorer.ui.SNK.characters

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.extra.opexplorer.R
import com.extra.opexplorer.databinding.FragmentSnkCharactersBinding
import com.extra.opexplorer.ui.common.SNK.SnkCharactersAdapter
import com.extra.opexplorer.viewmodel.SNK.SnkCharactersViewModel

class snkCharactersFragment : Fragment() {
    private lateinit var binding: FragmentSnkCharactersBinding
    private lateinit var viewModel: SnkCharactersViewModel
    private lateinit var adapter: SnkCharactersAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSnkCharactersBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(this)[SnkCharactersViewModel::class.java]

        adapter = SnkCharactersAdapter { character ->
            val bundle = Bundle()
            bundle.putSerializable("character", character)
            findNavController().navigate(
                R.id.action_snkCharactersFragment_to_snkCharacterDetailFragment,
                bundle
            )
        }

        binding.recyclerCharacters.adapter = adapter

        binding.recyclerCharacters.layoutManager = LinearLayoutManager(requireContext())

        viewModel.characters.observe(viewLifecycleOwner) { list ->
            adapter.submitList(list)
        }

        viewModel.loadCharacters()
    }
}
