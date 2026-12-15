package com.example.fieldvision

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Rect
import android.util.AttributeSet
import android.view.View
import org.tensorflow.lite.task.vision.detector.Detection
import kotlin.math.max

class OverlayView(context: Context, attrs: AttributeSet?) : View(context, attrs) {

    private var results: List<Detection> = emptyList()
    private var imageWidth = 1
    private var imageHeight = 1

    private val boxPaint = Paint().apply {
        color = Color.GREEN
        style = Paint.Style.STROKE
        strokeWidth = 6f
    }

    private val textBackgroundPaint = Paint().apply {
        color = Color.BLACK
        alpha = 170
        style = Paint.Style.FILL
    }

    private val textPaint = Paint().apply {
        color = Color.WHITE
        textSize = 40f
        isAntiAlias = true
    }

    private val textBounds = Rect()

    fun setResults(
        detections: List<Detection>,
        imageHeight: Int,
        imageWidth: Int
    ) {
        results = detections
        this.imageHeight = imageHeight
        this.imageWidth = imageWidth
        invalidate()
    }

    fun clear() {
        results = emptyList()
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val scale = max(width.toFloat() / imageWidth, height.toFloat() / imageHeight)
        val offsetX = (width - imageWidth * scale) / 2f
        val offsetY = (height - imageHeight * scale) / 2f

        for (detection in results) {
            val box = detection.boundingBox
            val left = box.left * scale + offsetX
            val top = box.top * scale + offsetY
            val right = box.right * scale + offsetX
            val bottom = box.bottom * scale + offsetY

            canvas.drawRect(left, top, right, bottom, boxPaint)

            val category = detection.categories.firstOrNull() ?: continue
            val label = "${category.label} ${(category.score * 100).toInt()}%"

            textPaint.getTextBounds(label, 0, label.length, textBounds)
            val textWidth = textBounds.width() + 16f
            val textHeight = textBounds.height() + 16f

            canvas.drawRect(left, top, left + textWidth, top + textHeight, textBackgroundPaint)
            canvas.drawText(label, left + 8f, top + textHeight - 8f, textPaint)
        }
    }
}