package com.lcworld.haiwainet.framework.widget

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.View
import android.view.animation.LinearInterpolator
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.framework.util.ScreenUtil

class AutoProgress @JvmOverloads constructor(
        context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {
    val dp1 = ScreenUtil.dip2px(context, 1f)
    val paint = Paint().apply {
        style = Paint.Style.STROKE
        strokeWidth = dp1.toFloat()
        color = Color.WHITE
        isAntiAlias = true
    }
    val bitmap = BitmapFactory.decodeResource(resources, R.mipmap.next_play).let {
        val mt = Matrix()
        val realSize = ScreenUtil.dip2px(context, 40f)
        mt.setScale(realSize / it.width.toFloat(), realSize / it.height.toFloat())
        Bitmap.createBitmap(it, 0, 0, it.width, it.height, mt, true)
    }
    val rectF: RectF = RectF(dp1.toFloat(), dp1.toFloat(), bitmap.width.toFloat() - dp1, bitmap.height.toFloat() - dp1)
    var angle: Float = 0f
    val valueAnimator: ValueAnimator = ObjectAnimator.ofFloat(0f, 360f).apply {
        duration = 5000
        interpolator = LinearInterpolator()
        addUpdateListener {
            angle = animatedValue as Float
            invalidate()
        }

        addListener(object :AnimatorListenerAdapter(){
            override fun onAnimationEnd(animation: Animator) {
                super.onAnimationEnd(animation)
                if (!isCancel) {
                    listen?.invoke(Unit)
                }
            }
        })

    }

    var isCancel = false

    override fun onDraw(canvas: Canvas?) {
        super.onDraw(canvas)
        canvas?.drawBitmap(bitmap, (width - bitmap.width).toFloat() / 2, (height - bitmap.height).toFloat() / 2, null)
        canvas?.drawArc(rectF, -90f, angle, false, paint)
    }

    fun start() {
        isCancel = false
        valueAnimator.start()
    }

    fun cancel() {
        isCancel = true
        valueAnimator.cancel()
        angle = 0f
        invalidate()
    }

    private var listen: ((Unit) -> Unit)? = null

    fun setEndListen(listen: ((Unit) -> Unit)) {
        this.listen = listen
    }
}