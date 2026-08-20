package com.smartplantdoctor.app.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * A single leaf diagnosis, persisted locally so the user can review it later.
 */
@Entity(tableName = "diagnoses")
data class DiagnosisEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    /** Raw classifier label, e.g. "tomato early blight". */
    val label: String,
    /** Human-friendly plant name, e.g. "Tomato". */
    val plant: String,
    /** Human-friendly disease name, e.g. "Early Blight" or "Healthy". */
    val disease: String,
    /** Confidence in the top prediction, 0f..1f. */
    val confidence: Float,
    /** Absolute path to the saved leaf image. */
    val imagePath: String,
    /** Epoch milliseconds of when the scan was taken. */
    val createdAt: Long
)
