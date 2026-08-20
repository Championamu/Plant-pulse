package com.smartplantdoctor.app.ui.diagnose

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.smartplantdoctor.app.R
import com.smartplantdoctor.app.data.DiseaseCatalog
import com.smartplantdoctor.app.databinding.FragmentDiagnoseBinding
import com.smartplantdoctor.app.ml.PlantDiseaseClassifier
import com.smartplantdoctor.app.util.ImageUtils
import com.smartplantdoctor.app.viewmodel.DiagnosisViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

class DiagnoseFragment : Fragment() {

    private var _binding: FragmentDiagnoseBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DiagnosisViewModel by viewModels()

    private lateinit var classifier: PlantDiseaseClassifier
    private var pendingPhotoPath: String? = null

    private val takePicture =
        registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
            val path = pendingPhotoPath
            pendingPhotoPath = null
            if (success && path != null) {
                handleFile(path)
            }
        }

    private val pickImage =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                try {
                    onImageReady(ImageUtils.fromUri(requireContext(), uri, MAX_DIM))
                } catch (e: Exception) {
                    toast(R.string.error_processing_image)
                }
            }
        }

    private val cameraPermission =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            if (granted) launchCamera() else toast(R.string.camera_permission_denied)
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        classifier = PlantDiseaseClassifier(requireContext())
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDiagnoseBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnTakePhoto.setOnClickListener { onTakePhotoClicked() }
        binding.btnPickGallery.setOnClickListener { pickImage.launch("image/*") }
    }

    private fun onTakePhotoClicked() {
        val granted = ContextCompat.checkSelfPermission(
            requireContext(), Manifest.permission.CAMERA
        ) == PackageManager.PERMISSION_GRANTED
        if (granted) launchCamera() else cameraPermission.launch(Manifest.permission.CAMERA)
    }

    private fun launchCamera() {
        val dir = File(requireContext().cacheDir, "diagnoses").apply { mkdirs() }
        val file = File(dir, "scan_${System.currentTimeMillis()}.jpg")
        pendingPhotoPath = file.absolutePath
        val uri = FileProvider.getUriForFile(
            requireContext(),
            "${requireContext().packageName}.fileprovider",
            file
        )
        takePicture.launch(uri)
    }

    private fun handleFile(path: String) {
        try {
            onImageReady(ImageUtils.fromFile(path, MAX_DIM))
        } catch (e: Exception) {
            toast(R.string.error_processing_image)
        } finally {
            runCatching { File(path).delete() }
        }
    }

    private fun onImageReady(bitmap: Bitmap) {
        val savedPath = ImageUtils.saveToInternal(
            requireContext(), bitmap, "scan_${System.currentTimeMillis()}.jpg"
        )
        analyze(bitmap, savedPath)
    }

    private fun analyze(bitmap: Bitmap, savedPath: String) {
        setLoading(true)
        viewLifecycleOwner.lifecycleScope.launch {
            val results = withContext(Dispatchers.Default) {
                try {
                    classifier.classify(bitmap)
                } catch (e: Exception) {
                    null
                }
            }
            if (results.isNullOrEmpty()) {
                setLoading(false)
                toast(R.string.error_inference)
                return@launch
            }
            val top = results.first()
            val info = DiseaseCatalog.lookup(top.label)
            val plant = info?.plant ?: getString(R.string.unknown_plant)
            val disease = info?.disease ?: top.label

            viewModel.add(
                label = top.label,
                plant = plant,
                disease = disease,
                confidence = top.confidence,
                imagePath = savedPath
            ) { id ->
                val currentBinding = _binding
                if (currentBinding == null) return@add
                currentBinding.analyzingPanel.visibility = View.GONE
                currentBinding.btnTakePhoto.isEnabled = true
                currentBinding.btnPickGallery.isEnabled = true
                findNavController().navigate(
                    R.id.detailFragment,
                    bundleOf("diagnosisId" to id)
                )
            }
        }
    }

    private fun setLoading(loading: Boolean) {
        binding.analyzingPanel.visibility = if (loading) View.VISIBLE else View.GONE
        binding.btnTakePhoto.isEnabled = !loading
        binding.btnPickGallery.isEnabled = !loading
    }

    private fun toast(resId: Int) {
        Toast.makeText(requireContext(), resId, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onDestroy() {
        super.onDestroy()
        classifier.close()
    }

    companion object {
        private const val MAX_DIM = 2048
    }
}
