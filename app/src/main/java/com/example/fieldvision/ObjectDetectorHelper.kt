package com.example.fieldvision

import android.content.Context
import android.graphics.Bitmap
import android.os.SystemClock
import org.tensorflow.lite.support.image.ImageProcessor
import org.tensorflow.lite.support.image.TensorImage
import org.tensorflow.lite.support.image.ops.Rot90Op
import org.tensorflow.lite.task.core.BaseOptions
import org.tensorflow.lite.task.vision.detector.Detection
import org.tensorflow.lite.task.vision.detector.ObjectDetector

class ObjectDetectorHelper(
    private val context: Context,
    private val threshold: Float = 0.4f,
    private val maxResults: Int = 5,
    private val numThreads: Int = 2,
    private val listener: DetectorListener
) {

    private var objectDetector: ObjectDetector? = null

    init {
        setupObjectDetector()
    }

    private fun setupObjectDetector() {
        val baseOptions = BaseOptions.builder()
            .setNumThreads(numThreads)
            .build()

        val options = ObjectDetector.ObjectDetectorOptions.builder()
            .setBaseOptions(baseOptions)
            .setScoreThreshold(threshold)
            .setMaxResults(maxResults)
            .build()

        try {
            objectDetector = ObjectDetector.createFromFileAndOptions(
                context,
                MODEL_FILE,
                options
            )
        } catch (e: Exception) {
            listener.onError("Model yüklenemedi: ${e.message}")
        }
    }

    fun detect(bitmap: Bitmap, imageRotation: Int) {
        val detector = objectDetector ?: return

        val startTime = SystemClock.uptimeMillis()

        val imageProcessor = ImageProcessor.Builder()
            .add(Rot90Op(-imageRotation / 90))
            .build()

        val tensorImage = imageProcessor.process(TensorImage.fromBitmap(bitmap))
        val results = detector.detect(tensorImage)

        val inferenceTime = SystemClock.uptimeMillis() - startTime

        listener.onResults(
            results,
            inferenceTime,
            tensorImage.height,
            tensorImage.width
        )
    }

    fun close() {
        objectDetector?.close()
        objectDetector = null
    }

    interface DetectorListener {
        fun onError(error: String)
        fun onResults(
            results: List<Detection>?,
            inferenceTime: Long,
            imageHeight: Int,
            imageWidth: Int
        )
    }

    companion object {
        private const val MODEL_FILE = "efficientdet_lite0.tflite"
    }
}