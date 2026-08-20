package com.smartplantdoctor.app.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.smartplantdoctor.app.R
import com.smartplantdoctor.app.databinding.FragmentHomeBinding
import com.smartplantdoctor.app.viewmodel.DiagnosisViewModel

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DiagnosisViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnScan.setOnClickListener {
            findNavController().navigate(R.id.diagnoseFragment)
        }
        binding.cardCare.setOnClickListener {
            findNavController().navigate(R.id.careFragment)
        }
        binding.cardHistory.setOnClickListener {
            findNavController().navigate(R.id.historyFragment)
        }

        viewModel.scanCount.observe(viewLifecycleOwner) { count ->
            binding.textScanCount.text = count.toString()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
