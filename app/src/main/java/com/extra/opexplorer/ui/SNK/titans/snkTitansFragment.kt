package com.extra.opexplorer.ui.SNK.titans

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.extra.opexplorer.R
import com.extra.opexplorer.databinding.FragmentSnkTitansBinding
import com.extra.opexplorer.ui.common.SNK.SnkTitansAdapter
import com.extra.opexplorer.viewmodel.SNK.SnkTitansViewModel


class snkTitansFragment : Fragment() {

    private lateinit var binding: FragmentSnkTitansBinding
    private lateinit var viewModel: SnkTitansViewModel
    private lateinit var adapter: SnkTitansAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding= FragmentSnkTitansBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel= ViewModelProvider(this)[SnkTitansViewModel::class.java]

        adapter= SnkTitansAdapter { tit ->
            val bundle= Bundle()
            bundle.putSerializable("tit", tit)
            findNavController().navigate(
                R.id.action_snkTitansFragment_to_snkTitanDetailFragment,
                bundle
            )
        }

        binding.recyclerTitanss.adapter= adapter
        binding.recyclerTitanss.layoutManager = LinearLayoutManager(requireContext())

        viewModel.tit.observe(viewLifecycleOwner) { list ->
            adapter.submitList(list)
        }

        viewModel.loadTitans()

    }

}