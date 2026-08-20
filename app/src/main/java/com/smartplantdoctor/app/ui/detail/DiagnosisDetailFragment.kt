package com.smartplantdoctor.app.ui.detail

import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.smartplantdoctor.app.R
import com.smartplantdoctor.app.data.DiseaseCatalog
import com.smartplantdoctor.app.data.db.DiagnosisEntity
import com.smartplantdoctor.app.databinding.FragmentDetailBinding
import com.smartplantdoctor.app.util.ImageUtils
import com.smartplantdoctor.app.viewmodel.DiagnosisViewModel
import kotlinx.coroutines.launch
import java.io.File
import kotlin.math.roundToInt

class DiagnosisDetailFragment : Fragment() {

    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DiagnosisViewModel by viewModels()

    private var entity: DiagnosisEntity? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnScanAnother.setOnClickListener {
            findNavController().navigate(R.id.diagnoseFragment)
        }
        binding.btnDelete.setOnClickListener {
            entity?.let {
                viewModel.delete(it)
                findNavController().navigateUp()
            }
        }

        val id = requireArguments().getLong("diagnosisId", -1L)
        if (id >= 0) {
            viewLifecycleOwner.lifecycleScope.launch {
                val loaded = viewModel.getById(id)
                if (loaded != null) {
                    entity = loaded
                    bind(loaded)
                }
            }
        }
    }

    private fun bind(item: DiagnosisEntity) {
        val info = DiseaseCatalog.lookup(item.label)

        // Image
        runCatching {
            ImageUtils.decodeSampled(File(item.imagePath).readBytes(), 1200)
        }.onSuccess { binding.image.setImageBitmap(it) }

        // Badge
        val healthy = info?.isHealthy ?: false
        val badgeBg = binding.badge.background.mutate()
        if (healthy) {
            binding.badge.text = getString(R.string.detail_healthy_badge)
            binding.badge.setTextColor(Color.parseColor("#1B5E20"))
            badgeBg.setTint(Color.parseColor("#A5D6A7"))
        } else {
            binding.badge.text = getString(R.string.detail_disease_badge)
            binding.badge.setTextColor(Color.parseColor("#B71C1C"))
            badgeBg.setTint(Color.parseColor("#FFCDD2"))
        }

        binding.textPlant.text = item.plant
        binding.textDisease.text = item.disease

        // Confidence
        val percent = (item.confidence * 100).roundToInt().coerceIn(0, 100)
        binding.confidenceBar.progress = percent
        binding.textConfidence.text = getString(R.string.percent_format, percent)
        val barColor = when {
            item.confidence >= 0.75f -> Color.parseColor("#2E7D32")
            item.confidence >= 0.5f -> Color.parseColor("#F9A825")
            else -> Color.parseColor("#C62828")
        }
        binding.confidenceBar.progressTintList = ColorStateList.valueOf(barColor)
        binding.lowConfidenceNote.visibility =
            if (item.confidence < 0.5f) View.VISIBLE else View.GONE

        // Disease information
        binding.textSymptoms.text = bullets(info?.symptoms)
        binding.textTreatment.text = bullets(info?.treatment)
        binding.textPrevention.text = bullets(info?.prevention)
    }

    private fun bullets(items: List<String>?): String {
        if (items.isNullOrEmpty()) return getString(R.string.detail_none)
        return items.joinToString("\n") { "•  $it" }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
