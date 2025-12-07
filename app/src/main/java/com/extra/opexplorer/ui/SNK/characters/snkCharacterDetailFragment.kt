package com.extra.opexplorer.ui.SNK.characters

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.bumptech.glide.Glide
import com.extra.opexplorer.data.model.SNK.Char.Result
import com.extra.opexplorer.databinding.FragmentSnkCharacterDetailBinding

class snkCharacterDetailFragment : Fragment() {

    private lateinit var binding: FragmentSnkCharacterDetailBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSnkCharacterDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val character = arguments?.getSerializable("character") as? Result

        if (character != null) {
            setData(character)
        }
    }

    private fun setData(character: Result) {
        binding.apply {

            Glide.with(requireContext())
                .load(character.img)
                .into(imgCharacterDetail)

            txtNameDetail.text = character.name
            txtOccupationDetail.text = character.occupation

            txtAge.text = "Edad: ${character.age}"
            txtGender.text = "Género: ${character.gender}"
            txtBirthplace.text = "Lugar de nacimiento: ${character.birthplace}"
            txtStatus.text = "Estado: ${character.status}"
        }
    }
}
