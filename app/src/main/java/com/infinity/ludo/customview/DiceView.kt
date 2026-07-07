package com.infinity.ludo.customview

import android.animation.ObjectAnimator
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator

class DiceView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private var currentValue = 1
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private var rollListener: ((Int) -> Unit)? = null

    init {
        paint.color = Color.WHITE
        paint.style = Paint.Style.FILL
    }

    fun rollDice(listener: (Int) -> Unit) {
        rollListener = listener
        // Animate rotation
        val anim = ObjectAnimator.ofFloat(this, "rotation", 0f, 720f)
        anim.duration = 500
        anim.interpolator = AccelerateDecelerateInterpolator()
        anim.start()
        // After animation, generate random value
        postDelayed({
            currentValue = (1..6).random()
            invalidate()
            rollListener?.invoke(currentValue)
        }, 500)
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val size = Math.min(width, height).toFloat()
        val cx = width / 2f
        val cy = height / 2f
        val radius = size * 0.4f
        paint.color = Color.WHITE
        canvas.drawCircle(cx, cy, radius, paint)
        paint.color = Color.BLACK
        paint.textSize = radius * 0.8f
        paint.textAlign = Paint.Align.CENTER
        canvas.drawText(currentValue.toString(), cx, cy + paint.textSize * 0.3f, paint)
    }
}
