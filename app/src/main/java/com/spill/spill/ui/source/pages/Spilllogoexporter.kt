
package com.spill.spill.ui.source.pages

import android.content.ContentValues
import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PorterDuff
import android.graphics.Typeface
import android.os.Build
import android.provider.MediaStore

fun exportSpillLogo(context: Context): Boolean {

    val bitmap = Bitmap.createBitmap(
        512,
        512,
        Bitmap.Config.ARGB_8888
    )

    val canvas = Canvas(bitmap)

    // Transparent background
    canvas.drawColor(
        android.graphics.Color.TRANSPARENT,
        PorterDuff.Mode.CLEAR
    )

    // Speech bubble
    val bubblePath = Path().apply {

        moveTo(256f, 61.44f)

        cubicTo(
            435.2f, 61.44f,
            465.92f, 179.2f,
            450.56f, 271.36f
        )

        cubicTo(
            440.32f, 389.12f,
            348.16f, 430.08f,
            245.76f, 419.84f
        )

        lineTo(128f, 465.92f)
        lineTo(158.72f, 394.24f)

        cubicTo(
            61.44f, 348.16f,
            51.2f, 179.2f,
            138.24f, 97.28f
        )

        cubicTo(
            174.08f, 66.56f,
            215.04f, 61.44f,
            256f, 61.44f
        )
    }

    val bubblePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = android.graphics.Color.rgb(255, 194, 186)
        style = Paint.Style.STROKE
        strokeWidth = 36f
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }

    canvas.drawPath(bubblePath, bubblePaint)

    // Letter S
    val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = android.graphics.Color.BLACK
        textSize = 300f
        textAlign = Paint.Align.CENTER
        typeface = Typeface.create(
            "sans-serif",
            Typeface.BOLD
        )
    }

    canvas.drawText("S", 256f, 336f, textPaint)

    // Save to Pictures/Spill
    val values = ContentValues().apply {
        put(
            MediaStore.Images.Media.DISPLAY_NAME,
            "spill_logo.png"
        )
        put(
            MediaStore.Images.Media.MIME_TYPE,
            "image/png"
        )

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            put(
                MediaStore.Images.Media.RELATIVE_PATH,
                "Pictures/Spill"
            )
        }
    }

    return try {

        val uri = context.contentResolver.insert(
            MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
            values
        ) ?: return false

        val saved = context.contentResolver.openOutputStream(uri)?.use {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, it)
        } ?: false

        if (!saved) {
            context.contentResolver.delete(uri, null, null)
        }

        bitmap.recycle()

        saved

    } catch (e: Exception) {

        bitmap.recycle()
        e.printStackTrace()
        false
    }
}
