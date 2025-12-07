package com.extra.opexplorer.ui.OP.crews

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.Navigation.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.extra.opexplorer.R
import com.extra.opexplorer.databinding.FragmentCrewsBinding
import com.extra.opexplorer.ui.common.OP.CrewsAdapter
import com.extra.opexplorer.viewmodel.OP.CrewsViewModel


class CrewsFragment : Fragment() {
    private lateinit var binding: FragmentCrewsBinding
    private val viewModel: CrewsViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentCrewsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        binding.recycler.layoutManager = LinearLayoutManager(requireContext())

        viewModel.crews.observe(viewLifecycleOwner) { list ->
            binding.recycler.adapter = CrewsAdapter(list) { item ->

                val bundle = Bundle().apply {
                    putInt("id", item.id)
                }

                findNavController(view)
                    .navigate(R.id.crewDetailFragment, bundle)
            }
        }

        viewModel.loading.observe(viewLifecycleOwner) { isLoading ->
            binding.progress.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        viewModel.loadCrews()
    }
}
