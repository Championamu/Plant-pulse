package com.smartplantdoctor.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.smartplantdoctor.app.PlantDoctorApp
import com.smartplantdoctor.app.data.db.DiagnosisEntity
import com.smartplantdoctor.app.repository.DiagnosisRepository
import kotlinx.coroutines.launch

/**
 * Exposes the diagnosis history and mutation operations to the UI.
 */
class DiagnosisViewModel(application: Application) : AndroidViewModel(application) {

    private val repository =
        DiagnosisRepository((application as PlantDoctorApp).database.diagnosisDao())

    val history: LiveData<List<DiagnosisEntity>> = repository.history.asLiveData()

    val scanCount: LiveData<Int> = repository.scanCount.asLiveData()

    fun add(
        label: String,
        plant: String,
        disease: String,
        confidence: Float,
        imagePath: String,
        onSaved: (Long) -> Unit
    ) {
        viewModelScope.launch {
            val id = repository.insert(
                DiagnosisEntity(
                    label = label,
                    plant = plant,
                    disease = disease,
                    confidence = confidence,
                    imagePath = imagePath,
                    createdAt = System.currentTimeMillis()
                )
            )
            onSaved(id)
        }
    }

    suspend fun getById(id: Long): DiagnosisEntity? = repository.getById(id)

    fun delete(entity: DiagnosisEntity) {
        viewModelScope.launch { repository.delete(entity) }
    }
}
