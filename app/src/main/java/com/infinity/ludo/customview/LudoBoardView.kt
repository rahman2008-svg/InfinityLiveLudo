package com.infinity.ludo.customview

import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import com.infinity.ludo.model.Token

class LudoBoardView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private var tokenClickListener: ((Token) -> Unit)? = null

    fun setOnTokenClickListener(listener: (Token) -> Unit) {
        tokenClickListener = listener
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        // Draw board background
        val paint = Paint(Paint.ANTI_ALIAS_FLAG)
        paint.color = Color.parseColor("#4CAF50")
        canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), paint)

        // Draw grid and cells
        // For simplicity, we just draw a placeholder
        paint.color = Color.WHITE
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = 4f
        val cellSize = width / 15f
        for (i in 0..14) {
            canvas.drawLine(i * cellSize, 0f, i * cellSize, height.toFloat(), paint)
            canvas.drawLine(0f, i * cellSize, width.toFloat(), i * cellSize, paint)
        }
        // Draw tokens (simplified)
        // In real game, iterate over tokens and draw circles
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        if (event.action == MotionEvent.ACTION_DOWN) {
            // Determine which token is clicked (if any) and invoke listener
            // Placeholder: just trigger with a dummy token
            tokenClickListener?.invoke(Token(0, 0, "Red"))
            return true
        }
        return super.onTouchEvent(event)
    }
}
