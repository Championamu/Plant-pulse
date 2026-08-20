package com.smartplantdoctor.app.ui.history

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.smartplantdoctor.app.R
import com.smartplantdoctor.app.data.db.DiagnosisEntity
import com.smartplantdoctor.app.databinding.FragmentHistoryBinding
import com.smartplantdoctor.app.viewmodel.DiagnosisViewModel

class HistoryFragment : Fragment() {

    private var _binding: FragmentHistoryBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DiagnosisViewModel by viewModels()

    private val adapter = HistoryAdapter(
        onClick = { open(it) },
        onDelete = { confirmDelete(it) }
    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHistoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.recycler.layoutManager = LinearLayoutManager(requireContext())
        binding.recycler.adapter = adapter

        viewModel.history.observe(viewLifecycleOwner) { list ->
            adapter.submit(list)
            binding.emptyView.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    private fun open(entity: DiagnosisEntity) {
        findNavController().navigate(
            R.id.detailFragment,
            bundleOf("diagnosisId" to entity.id)
        )
    }

    private fun confirmDelete(entity: DiagnosisEntity) {
        MaterialAlertDialogBuilder(requireContext())
            .setMessage(R.string.history_delete_confirm)
            .setNegativeButton(R.string.cancel, null)
            .setPositiveButton(R.string.detail_delete) { _, _ -> viewModel.delete(entity) }
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
