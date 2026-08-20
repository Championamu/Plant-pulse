package com.smartplantdoctor.app.ml

/**
 * A single model prediction: a class label and its confidence in [0, 1].
 */
data class Classification(
    val label: String,
    val confidence: Float
)
