package com.example.fieldvision

import android.graphics.Bitmap
import android.graphics.Color
import kotlin.math.max
import kotlin.math.pow

object ImageEnhancer {

    private var pixelBuffer = IntArray(0)
    private val lut = IntArray(256)

    fun enhance(bitmap: Bitmap, gamma: Float = 0.6f) {
        val w = bitmap.width
        val h = bitmap.height
        val total = w * h

        if (pixelBuffer.size != total) {
            pixelBuffer = IntArray(total)
        }
        bitmap.getPixels(pixelBuffer, 0, w, 0, 0, w, h)

        val histogram = IntArray(256)
        for (p in pixelBuffer) {
            val luma = (Color.red(p) * 77 + Color.green(p) * 150 + Color.blue(p) * 29) shr 8
            histogram[luma]++
        }

        val lowCount = total / 100
        val highCount = total - lowCount
        var low = 0
        var high = 255
        var sum = 0
        for (i in 0..255) {
            sum += histogram[i]
            if (sum >= lowCount) { low = i; break }
        }
        sum = 0
        for (i in 0..255) {
            sum += histogram[i]
            if (sum >= highCount) { high = i; break }
        }
        val range = max(high - low, 1)

        for (i in 0..255) {
            val stretched = ((i - low).coerceIn(0, range)).toFloat() / range
            lut[i] = (255f * stretched.pow(gamma)).toInt().coerceIn(0, 255)
        }

        for (i in pixelBuffer.indices) {
            val p = pixelBuffer[i]
            pixelBuffer[i] = Color.argb(
                255,
                lut[Color.red(p)],
                lut[Color.green(p)],
                lut[Color.blue(p)]
            )
        }

        bitmap.setPixels(pixelBuffer, 0, w, 0, 0, w, h)
    }
}