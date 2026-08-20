package com.smartplantdoctor.app

import android.app.Application
import com.smartplantdoctor.app.data.db.AppDatabase

/**
 * Application entry point. Owns the process-wide singletons such as the
 * Room database.
 */
class PlantDoctorApp : Application() {

    val database: AppDatabase by lazy { AppDatabase.getInstance(this) }
}
