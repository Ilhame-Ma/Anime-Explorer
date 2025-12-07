package com.extra.opexplorer.ui.OP.crews

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.extra.opexplorer.databinding.FragmentCrewDetailBinding
import com.extra.opexplorer.viewmodel.OP.CrewDetailViewModel

class CrewDetailFragment : Fragment() {

    private lateinit var binding: FragmentCrewDetailBinding
    private val viewModel: CrewDetailViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentCrewDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val id = arguments?.getInt("id") ?: 1

        viewModel.loadCrew(id)

        viewModel.crew.observe(viewLifecycleOwner) { item ->

            binding.name.text = item.name
            binding.status.text = "Estado: ${item.status}"
            binding.number.text = "Miembros: ${item.number}"
            binding.romanName.text = "Romanji: ${item.roman_name}"

            binding.cardCrew.visibility = View.VISIBLE
        }

        viewModel.loading.observe(viewLifecycleOwner) { isLoading ->
            binding.progress.visibility = if (isLoading) View.VISIBLE else View.GONE

            if (isLoading) binding.cardCrew.visibility = View.INVISIBLE
        }

        binding.btnBack.setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }
    }
}