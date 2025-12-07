package com.extra.opexplorer.ui.SNK.locations

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.extra.opexplorer.R
import com.extra.opexplorer.databinding.FragmentSnkLocationsBinding
import com.extra.opexplorer.ui.common.SNK.SnkLocationsAdapter
import com.extra.opexplorer.viewmodel.SNK.SnkLocatoinsViewModel


class snkLocationsFragment : Fragment() {

    private lateinit var binding: FragmentSnkLocationsBinding
    private lateinit var viewModel: SnkLocatoinsViewModel
    private lateinit var adapter: SnkLocationsAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentSnkLocationsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel= ViewModelProvider(this)[SnkLocatoinsViewModel::class.java]

        adapter= SnkLocationsAdapter { loc ->
            val bundle= Bundle()
            bundle.putSerializable("loc", loc)
            findNavController().navigate(
                R.id.action_snkLocationsFragment_to_snkLocationDetailFragment,
                bundle
            )
        }

        binding.recyclerLocations.adapter= adapter
        binding.recyclerLocations.layoutManager = LinearLayoutManager(requireContext())

        viewModel.loc.observe(viewLifecycleOwner) { list ->
            adapter.submitList(list)
        }

        viewModel.loadLocations()

    }

}