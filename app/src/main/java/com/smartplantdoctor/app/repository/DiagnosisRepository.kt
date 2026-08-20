package com.smartplantdoctor.app.repository

import com.smartplantdoctor.app.data.db.DiagnosisDao
import com.smartplantdoctor.app.data.db.DiagnosisEntity
import kotlinx.coroutines.flow.Flow

/**
 * Single source of truth for diagnosis records.
 */
class DiagnosisRepository(private val dao: DiagnosisDao) {

    val history: Flow<List<DiagnosisEntity>> = dao.getAll()

    val scanCount: Flow<Int> = dao.count()

    suspend fun insert(entity: DiagnosisEntity): Long = dao.insert(entity)

    suspend fun getById(id: Long): DiagnosisEntity? = dao.getById(id)

    suspend fun delete(entity: DiagnosisEntity) = dao.delete(entity)
}
