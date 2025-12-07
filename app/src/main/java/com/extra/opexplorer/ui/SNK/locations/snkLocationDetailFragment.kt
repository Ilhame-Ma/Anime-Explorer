package com.extra.opexplorer.ui.SNK.locations

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.extra.opexplorer.data.model.SNK.Loc.ResultLoc
import com.extra.opexplorer.databinding.FragmentSnkLocationDetailBinding
import com.extra.opexplorer.viewmodel.SNK.SnkLocatoinsViewModel

class snkLocationDetailFragment : Fragment() {

    private lateinit var binding: FragmentSnkLocationDetailBinding
    private lateinit var viewModel: SnkLocatoinsViewModel


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding= FragmentSnkLocationDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(this)[SnkLocatoinsViewModel::class.java]

        val loc = arguments?.getSerializable("loc") as? ResultLoc

        if (loc!=null){
            setData(loc)

            viewModel.loadEpisode(loc.debut)

            viewModel.episode.observe(viewLifecycleOwner) { ep ->
                Glide.with(requireContext())
                    .load(ep.img)
                    .into(binding.imgEp)

                binding.txtEpName.text = ep.name
                binding.txtEpCode.text = ep.episode
            }

        }
    }

    private fun setData(loc: ResultLoc) {
        binding.apply {

            Glide.with(requireContext())
                .load(loc.img)
                .into(imgLoc)

            txtName.text = loc.name

            txtReg.text = "Región: ${loc.region}"
            txtTer.text = "Territorio: ${loc.territory}"
        }
    }
}