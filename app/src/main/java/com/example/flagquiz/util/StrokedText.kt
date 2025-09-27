package com.example.flagquiz.util

import android.graphics.Canvas
import android.graphics.Paint
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.unit.dp


@Composable
fun StrokedText(
    text: String,
    fontSize: Float = 42f, // adjust size
    strokeWidth: Float = 4f,
    fillColor: Int = android.graphics.Color.parseColor("#FF5722"),
    strokeColor: Int = android.graphics.Color.BLACK
) {
    Canvas(modifier = Modifier.height(50.dp)) {
        val paint = Paint().apply {
            isAntiAlias = true
            textSize = fontSize
            textAlign = Paint.Align.LEFT
            style = Paint.Style.STROKE
            this.strokeWidth = strokeWidth
            color = strokeColor
        }

        val fillPaint = Paint().apply {
            isAntiAlias = true
            textSize = fontSize
            textAlign = Paint.Align.LEFT
            style = Paint.Style.FILL
            color = fillColor
        }

        drawContext.canvas.nativeCanvas.apply {
            val y = size.height / 2 + fontSize / 3 // center alignment tweak
            drawText(text, 0f, y, paint)      // Stroke (border)
            drawText(text, 0f, y, fillPaint)  // Fill
        }
    }
}
