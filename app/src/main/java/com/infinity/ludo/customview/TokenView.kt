package com.infinity.ludo.customview

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View

class TokenView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : View(context, attrs) {
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    var color: String = "#FF0000"
        set(value) {
            field = value
            invalidate()
        }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        paint.color = Color.parseColor(color)
        val cx = width / 2f
        val cy = height / 2f
        val radius = Math.min(width, height) * 0.4f
        canvas.drawCircle(cx, cy, radius, paint)
    }
}
