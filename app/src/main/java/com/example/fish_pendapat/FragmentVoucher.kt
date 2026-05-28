package com.example.fish_pendapat

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.fish_pendapat.databinding.FragmentVoucherBinding
import com.google.android.material.chip.Chip

class FragmentVoucher : Fragment() {

    private var _binding: FragmentVoucherBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentVoucherBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        binding.chipGroupFilter.setOnCheckedStateChangeListener { group, checkedIds ->
            val selectedChipId = checkedIds.firstOrNull()

            if (selectedChipId != null) {
                val chip = group.findViewById<Chip>(selectedChipId)
                val filterText = chip.text.toString()

                when (filterText) {
                    "Lebaran" -> {
                        binding.Lebaran.visibility = View.VISIBLE
                        binding.Hemat.visibility = View.GONE
                        binding.Dadakan.visibility = View.GONE
                    }
                    "Hemat" -> {
                        binding.Lebaran.visibility = View.GONE
                        binding.Hemat.visibility = View.VISIBLE
                        binding.Dadakan.visibility = View.GONE
                    }
                    "Dadakan" -> {
                        binding.Lebaran.visibility = View.GONE
                        binding.Hemat.visibility = View.GONE
                        binding.Dadakan.visibility = View.VISIBLE
                    }
                    else -> {
                        binding.Lebaran.visibility = View.GONE
                        binding.Hemat.visibility = View.GONE
                        binding.Dadakan.visibility = View.GONE
                    }
                }


            } else {
                binding.Lebaran.visibility = View.VISIBLE
                binding.Hemat.visibility = View.VISIBLE
                binding.Dadakan.visibility = View.VISIBLE
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}