package com.example.exp5

import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RadialGradient
import android.graphics.Shader
import android.util.AttributeSet
import android.view.View
import android.view.animation.LinearInterpolator
import kotlin.math.cos
import kotlin.math.sin

class AnimatedBackgroundView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)

    private var progress = 0f

    private val animator = ValueAnimator.ofFloat(0f, 1f).apply {

        duration = 16000L
        repeatCount = ValueAnimator.INFINITE
        interpolator = LinearInterpolator()

        addUpdateListener {
            progress = it.animatedValue as Float
            invalidate()
        }
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()

        if (!animator.isStarted) {
            animator.start()
        }
    }

    override fun onDetachedFromWindow() {
        animator.cancel()
        super.onDetachedFromWindow()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val w = width.toFloat()
        val h = height.toFloat()

        if (w <= 0f || h <= 0f) return

        // Deep futuristic base
        canvas.drawColor(Color.rgb(8, 12, 30))

        val angle = progress * Math.PI * 2.0

        // Electric Blue Aurora
        val blueX =
            w * 0.20f +
                    cos(angle * 0.70).toFloat() * w * 0.25f

        val blueY =
            h * 0.20f +
                    sin(angle * 0.70).toFloat() * h * 0.22f

        drawGlow(
            canvas,
            blueX,
            blueY,
            w * 0.58f,
            Color.rgb(79, 124, 255),
            125
        )

        // Neon Purple Aurora
        val purpleX =
            w * 0.82f +
                    sin(angle * 0.55).toFloat() * w * 0.22f

        val purpleY =
            h * 0.72f +
                    cos(angle * 0.55).toFloat() * h * 0.25f

        drawGlow(
            canvas,
            purpleX,
            purpleY,
            w * 0.60f,
            Color.rgb(139, 92, 246),
            115
        )

        // Pink Highlight
        val pinkX =
            w * 0.82f +
                    cos(angle * 1.20).toFloat() * w * 0.16f

        val pinkY =
            h * 0.25f +
                    sin(angle * 1.20).toFloat() * h * 0.18f

        drawGlow(
            canvas,
            pinkX,
            pinkY,
            w * 0.34f,
            Color.rgb(236, 72, 153),
            90
        )

        // Cyan Highlight
        val cyanX =
            w * 0.28f +
                    sin(angle * 1.05).toFloat() * w * 0.20f

        val cyanY =
            h * 0.76f +
                    cos(angle * 1.05).toFloat() * h * 0.18f

        drawGlow(
            canvas,
            cyanX,
            cyanY,
            w * 0.32f,
            Color.rgb(34, 211, 238),
            85
        )

        // Slight dark overlay for readability
        paint.shader = null
        paint.color = Color.argb(70, 5, 8, 25)

        canvas.drawRect(
            0f,
            0f,
            w,
            h,
            paint
        )
    }

    private fun drawGlow(
        canvas: Canvas,
        x: Float,
        y: Float,
        radius: Float,
        color: Int,
        alpha: Int
    ) {

        val gradient = RadialGradient(
            x,
            y,
            radius,
            intArrayOf(
                Color.argb(
                    alpha,
                    Color.red(color),
                    Color.green(color),
                    Color.blue(color)
                ),
                Color.argb(
                    (alpha * 0.45f).toInt(),
                    Color.red(color),
                    Color.green(color),
                    Color.blue(color)
                ),
                Color.argb(
                    (alpha * 0.12f).toInt(),
                    Color.red(color),
                    Color.green(color),
                    Color.blue(color)
                ),
                Color.TRANSPARENT
            ),
            floatArrayOf(
                0f,
                0.38f,
                0.70f,
                1f
            ),
            Shader.TileMode.CLAMP
        )

        paint.shader = gradient

        canvas.drawCircle(
            x,
            y,
            radius,
            paint
        )

        paint.shader = null
    }
}