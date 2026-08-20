package com.smartplantdoctor.app.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface DiagnosisDao {

    @Insert
    suspend fun insert(entity: DiagnosisEntity): Long

    @Query("SELECT * FROM diagnoses ORDER BY createdAt DESC")
    fun getAll(): Flow<List<DiagnosisEntity>>

    @Query("SELECT * FROM diagnoses WHERE id = :id")
    suspend fun getById(id: Long): DiagnosisEntity?

    @Query("SELECT COUNT(*) FROM diagnoses")
    fun count(): Flow<Int>

    @Delete
    suspend fun delete(entity: DiagnosisEntity)

    @Query("DELETE FROM diagnoses")
    suspend fun clear()
}
