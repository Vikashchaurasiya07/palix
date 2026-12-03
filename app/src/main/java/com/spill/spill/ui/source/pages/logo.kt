package com.spill.spill.ui.source.pages

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview(showBackground = true)
@Composable
fun Spill(modifier: Modifier = Modifier) {

    Canvas(
        modifier = modifier
            .padding(12.dp)
            .size(300.dp)
    ) {

        val bubbleColor = Color(0xFFFFC2BA)

        val bubblePath = Path().apply {

            // Start at top-left
            moveTo(size.width * 0.50f, size.height * 0.12f)

            // Top and right circular curve
            cubicTo(
                size.width * 0.85f, size.height * 0.12f,
                size.width * 0.91f, size.height * 0.35f,
                size.width * 0.88f, size.height * 0.53f
            )

            // Bottom-right curve
            cubicTo(
                size.width * 0.86f, size.height * 0.76f,
                size.width * 0.68f, size.height * 0.84f,
                size.width * 0.48f, size.height * 0.82f
            )

            // Tail
            lineTo(
                size.width * 0.25f,
                size.height * 0.91f
            )

            lineTo(
                size.width * 0.31f,
                size.height * 0.77f
            )

            // Bottom-left curve
            cubicTo(
                size.width * 0.12f, size.height * 0.68f,
                size.width * 0.10f, size.height * 0.35f,
                size.width * 0.27f, size.height * 0.19f
            )

            // Close top curve
            cubicTo(
                size.width * 0.34f, size.height * 0.13f,
                size.width * 0.42f, size.height * 0.12f,
                size.width * 0.50f, size.height * 0.12f
            )
        }


        drawPath(
            path = bubblePath,
            color = bubbleColor,
            style = Stroke(
                width = 36f,
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )
        )

        // Letter S
        drawContext.canvas.nativeCanvas.drawText(
            "S",
            size.width / 2,
            size.height / 2 + 80f,
            android.graphics.Paint().apply {
                color = android.graphics.Color.BLACK
                textSize = 300f
                textAlign = android.graphics.Paint.Align.CENTER
                typeface = android.graphics.Typeface.create(
                    "sans-serif",
                    android.graphics.Typeface.BOLD
                )
                isAntiAlias = true
            }
        )
    }
}
