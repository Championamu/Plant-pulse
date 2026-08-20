package com.smartplantdoctor.app.ml

import android.content.Context
import android.graphics.Bitmap
import org.tensorflow.lite.Interpreter
import java.io.FileInputStream
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.MappedByteBuffer
import java.nio.channels.FileChannel

/**
 * Runs the bundled PlantVillage model (38 classes) entirely on-device using
 * the TensorFlow Lite interpreter.
 *
 * The model is a float MobileNet-style network expecting an RGB input
 * normalized to [0, 1]. Input/output shapes are read from the model at
 * runtime so the classifier is robust to minor model variations.
 */
class PlantDiseaseClassifier(context: Context) {

    private val labels: List<String> = loadLabels(context)
    private var interpreter: Interpreter? = null

    @Volatile
    private var loaded = false

    /** Loads the interpreter if it has not been loaded yet. */
    @Synchronized
    fun ensureLoaded() {
        if (loaded) return
        interpreter = Interpreter(loadModelFile(context))
        loaded = true
    }

    /** Runs inference on [bitmap] and returns the top-k predictions. */
    fun classify(bitmap: Bitmap, k: Int = 3): List<Classification> {
        ensureLoaded()
        val itp = interpreter ?: error("Classifier failed to load")

        val spec = resolveInputSpec(itp.getInputTensor(0).shape())
        val resized = Bitmap.createScaledBitmap(bitmap, spec.width, spec.height, true)
        val buffer = bitmapToFloatBuffer(resized, spec)

        val outputShape = itp.getOutputTensor(0).shape()
        val numClasses = if (outputShape.isNotEmpty()) outputShape.last() else labels.size
        val output = Array(1) { FloatArray(numClasses) }

        itp.run(buffer, output)
        return topK(output[0], labels, k)
    }

    fun close() {
        interpreter?.close()
        interpreter = null
        loaded = false
    }

    // ------------------------------------------------------------------
    // Loading
    // ------------------------------------------------------------------

    private fun loadModelFile(context: Context): MappedByteBuffer {
        val fd = context.assets.openFd(MODEL_FILE)
        return FileInputStream(fd.fileDescriptor).channel.map(
            FileChannel.MapMode.READ_ONLY, fd.startOffset, fd.declaredLength
        )
    }

    private fun loadLabels(context: Context): List<String> =
        context.assets.open(LABELS_FILE).bufferedReader().useLines { lines ->
            lines.map { it.trim() }.filter { it.isNotEmpty() }.toList()
        }

    // ------------------------------------------------------------------
    // Pre-processing
    // ------------------------------------------------------------------

    private data class InputSpec(
        val height: Int,
        val width: Int,
        val channels: Int,
        val channelsFirst: Boolean
    )

    private fun resolveInputSpec(shape: IntArray): InputSpec {
        // Accepts [N,H,W,C], [N,C,H,W] or [H,W,C].
        return when {
            shape.size >= 4 -> {
                val a = shape[shape.size - 3]
                val b = shape[shape.size - 2]
                val c = shape[shape.size - 1]
                when {
                    c == 3 || c == 1 -> InputSpec(a, b, c, channelsFirst = false)
                    a == 3 || a == 1 -> InputSpec(b, c, a, channelsFirst = true)
                    else -> defaultSpec()
                }
            }
            shape.size == 3 -> InputSpec(shape[0], shape[1], shape[2], channelsFirst = false)
            else -> defaultSpec()
        }
    }

    private fun defaultSpec() = InputSpec(DEFAULT_SIZE, DEFAULT_SIZE, 3, channelsFirst = false)

    private fun bitmapToFloatBuffer(bitmap: Bitmap, spec: InputSpec): ByteBuffer {
        val pixels = IntArray(spec.width * spec.height)
        bitmap.getPixels(pixels, 0, spec.width, 0, 0, spec.width, spec.height)

        val buffer = ByteBuffer.allocateDirect(4 * spec.width * spec.height * spec.channels)
            .order(ByteOrder.nativeOrder())

        if (spec.channelsFirst) {
            val planes = Array(spec.channels) { FloatArray(spec.width * spec.height) }
            for (i in pixels.indices) {
                val p = pixels[i]
                if (spec.channels >= 1) planes[0][i] = (p shr 16 and 0xFF) / 255f
                if (spec.channels >= 2) planes[1][i] = (p shr 8 and 0xFF) / 255f
                if (spec.channels >= 3) planes[2][i] = (p and 0xFF) / 255f
            }
            for (c in 0 until spec.channels) {
                for (v in planes[c]) buffer.putFloat(v)
            }
        } else {
            for (p in pixels) {
                buffer.putFloat((p shr 16 and 0xFF) / 255f)
                if (spec.channels >= 2) buffer.putFloat((p shr 8 and 0xFF) / 255f)
                if (spec.channels >= 3) buffer.putFloat((p and 0xFF) / 255f)
            }
        }
        buffer.rewind()
        return buffer
    }

    private fun topK(probs: FloatArray, labels: List<String>, k: Int): List<Classification> =
        probs.indices
            .sortedByDescending { probs[it] }
            .take(k)
            .map { Classification(labels.getOrElse(it) { "Unknown" }, probs[it]) }

    companion object {
        private const val MODEL_FILE = "plant_disease_model.tflite"
        private const val LABELS_FILE = "plant_labels.txt"
        private const val DEFAULT_SIZE = 224
    }
}
