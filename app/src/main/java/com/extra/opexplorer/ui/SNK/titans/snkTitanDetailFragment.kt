package com.extra.opexplorer.ui.SNK.titans

import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.extra.opexplorer.data.model.SNK.Char.Result
import com.extra.opexplorer.data.model.SNK.Titans.ResultTit
import com.extra.opexplorer.databinding.FragmentSnkTitanDetailBinding
import com.extra.opexplorer.viewmodel.SNK.SnkTitansViewModel

class snkTitanDetailFragment : Fragment() {

    private lateinit var binding: FragmentSnkTitanDetailBinding
    private lateinit var viewModel: SnkTitansViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSnkTitanDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(this)[SnkTitansViewModel::class.java]
        val tit = arguments?.getSerializable("tit") as? ResultTit

        if (tit != null) {
            setData(tit)
            viewModel.loadInheritors(tit)
        }

        observeInheritors()
    }

    private fun setData(tit: ResultTit) {
        binding.apply {

            Glide.with(requireContext())
                .load(tit.img)
                .into(imgTit)

            txtName.text = tit.name
            txtAll.text = "Alianza: ${tit.allegiance}"
            txtheight.text = "Altura: ${tit.height}"

            txtcurrentInheritor.text = "Cargando..."

            addListToContainer(containerAbilities, tit.abilities, "Habilidades")

            containerFormerInheritors.removeAllViews()
        }
    }

    private fun addListToContainer(container: LinearLayout, items: List<String>, title: String) {
        val titleView = TextView(requireContext()).apply {
            text = "$title:"
            textSize = 18f
            setTypeface(null, Typeface.BOLD)
            setTextColor(Color.BLACK)
            setPadding(0, 8, 0, 8)
        }
        container.addView(titleView)

        items.forEach { item ->
            val textView = TextView(requireContext()).apply {
                text = "• $item"
                textSize = 15f
                setTextColor(Color.LTGRAY)
                setPadding(0, 4, 0, 4)
            }
            container.addView(textView)
        }
    }

    private fun addCharacterList(container: LinearLayout, items: List<Result>, title: String) {
        container.removeAllViews()

        val titleView = TextView(requireContext()).apply {
            text = "$title:"
            textSize = 18f
            setTypeface(null, Typeface.BOLD)
        }
        container.addView(titleView)

        items.forEach { char ->
            val textView = TextView(requireContext()).apply {
                text = "• ${char.name}"
                textSize = 16f
            }
            container.addView(textView)
        }
    }

    private fun observeInheritors() {
        viewModel.currentInheritor.observe(viewLifecycleOwner) { character ->
            if (character != null) {
                binding.txtcurrentInheritor.text = "Hereder@ actual: ${character.name}"
            } else {
                binding.txtcurrentInheritor.text = "Hereder@ actual: Desconocido"
            }
        }

        viewModel.formerInheritors.observe(viewLifecycleOwner) { list ->
            addCharacterList(binding.containerFormerInheritors, list, "Former Inheritors")
        }
    }
}