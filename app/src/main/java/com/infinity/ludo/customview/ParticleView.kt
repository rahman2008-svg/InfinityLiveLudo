package com.infinity.ludo.customview

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import kotlin.random.Random

class ParticleView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : View(context, attrs) {
    private val particles = mutableListOf<Particle>()
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)

    data class Particle(var x: Float, var y: Float, var vx: Float, var vy: Float, var color: Int, var radius: Float)

    fun emitParticles(cx: Float, cy: Float, count: Int = 20) {
        for (i in 0 until count) {
            val angle = Random.nextDouble(0.0, 2 * Math.PI)
            val speed = Random.nextFloat() * 10f + 5f
            val vx = (Math.cos(angle) * speed).toFloat()
            val vy = (Math.sin(angle) * speed).toFloat()
            val color = Color.rgb(Random.nextInt(256), Random.nextInt(256), Random.nextInt(256))
            particles.add(Particle(cx, cy, vx, vy, color, Random.nextFloat() * 10f + 5f))
        }
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val iterator = particles.iterator()
        while (iterator.hasNext()) {
            val p = iterator.next()
            p.x += p.vx
            p.y += p.vy
            p.vy += 0.5f // gravity
            p.radius *= 0.98f
            if (p.radius < 1f) {
                iterator.remove()
                continue
            }
            paint.color = p.color
            canvas.drawCircle(p.x, p.y, p.radius, paint)
        }
        if (particles.isNotEmpty()) {
            postInvalidateDelayed(16)
        }
    }
}
