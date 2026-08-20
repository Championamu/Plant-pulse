package com.smartplantdoctor.app.util

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import android.net.Uri
import androidx.exifinterface.media.ExifInterface
import java.io.ByteArrayInputStream
import java.io.File
import java.io.FileOutputStream

/**
 * Helpers for decoding, rotating and persisting leaf photos.
 */
object ImageUtils {

    /** Reads and (if needed) EXIF-rotates a bitmap from a content [Uri]. */
    fun fromUri(context: Context, uri: Uri, maxDim: Int = 2048): Bitmap {
        val bytes = context.contentResolver.openInputStream(uri)
            ?.use { it.readBytes() }
            ?: throw IllegalArgumentException("Cannot open image")
        var bitmap = decodeSampled(bytes, maxDim)
        bitmap = applyExifRotation(bitmap, exifOf(bytes))
        return bitmap
    }

    /** Reads and EXIF-rotates a bitmap from a file path. */
    fun fromFile(path: String, maxDim: Int = 2048): Bitmap {
        val bytes = File(path).readBytes()
        var bitmap = decodeSampled(bytes, maxDim)
        bitmap = applyExifRotation(bitmap, exifOf(bytes))
        return bitmap
    }

    fun decodeSampled(bytes: ByteArray, maxDim: Int): Bitmap {
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeByteArray(bytes, 0, bytes.size, bounds)
        var sample = 1
        while (bounds.outWidth / sample > maxDim || bounds.outHeight / sample > maxDim) {
            sample *= 2
        }
        val options = BitmapFactory.Options().apply { inSampleSize = sample }
        return BitmapFactory.decodeByteArray(bytes, 0, bytes.size, options)
            ?: throw IllegalArgumentException("Image decoding failed")
    }

    /** Persists a bitmap to the app-private "diagnoses" directory. */
    fun saveToInternal(context: Context, bitmap: Bitmap, fileName: String): String {
        val dir = File(context.filesDir, "diagnoses").apply { mkdirs() }
        val file = File(dir, fileName)
        FileOutputStream(file).use { out ->
            bitmap.compress(Bitmap.CompressFormat.JPEG, 92, out)
        }
        return file.absolutePath
    }

    private fun exifOf(bytes: ByteArray): ExifInterface? = try {
        ExifInterface(ByteArrayInputStream(bytes))
    } catch (e: Exception) {
        null
    }

    private fun applyExifRotation(bitmap: Bitmap, exif: ExifInterface?): Bitmap {
        if (exif == null) return bitmap
        val degrees = when (
            exif.getAttributeInt(
                ExifInterface.TAG_ORIENTATION,
                ExifInterface.ORIENTATION_NORMAL
            )
        ) {
            ExifInterface.ORIENTATION_ROTATE_90 -> 90f
            ExifInterface.ORIENTATION_ROTATE_180 -> 180f
            ExifInterface.ORIENTATION_ROTATE_270 -> 270f
            else -> 0f
        }
        if (degrees == 0f) return bitmap
        val matrix = Matrix().apply { postRotate(degrees) }
        val rotated = Bitmap.createBitmap(bitmap, 0, 0, bitmap.width, bitmap.height, matrix, true)
        if (rotated != bitmap) bitmap.recycle()
        return rotated
    }
}
