package com.lcworld.haiwainet.ui.utils

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.ObjectAnimator
import android.app.Activity
import android.util.Log
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.widget.FrameLayout
import android.widget.ImageView
import androidx.constraintlayout.widget.ConstraintLayout
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.framework.util.ScreenUtil
import kotlin.random.Random

/**
 * @description:打卡动画
 * @author: wangchao
 * @createTime :2023/11/14
 */
class ClockInAnimator(val activity:Activity) {
    private val addOneList = mutableListOf<ImageView>()
    private val clockList = mutableListOf<ImageView>()
    private var currentIndex = 0
    private val duration = 1500L
    private val transY = -200f
    fun attach2Window(){
        addOneList.clear()
        clockList.clear()
        val rootView = activity.findViewById<ViewGroup>(Window.ID_ANDROID_CONTENT)
        val viewWrapper = ConstraintLayout(activity)
        viewWrapper.id = R.id.cl_clockin_wrapper
        val params = FrameLayout.LayoutParams(
            ViewGroup.LayoutParams.WRAP_CONTENT,
            ViewGroup.LayoutParams.WRAP_CONTENT,
            Gravity.CENTER_HORIZONTAL or Gravity.BOTTOM
        )
        params.bottomMargin = ScreenUtil.getScreenHeight(activity)/2
        rootView.addView(viewWrapper,params)
        viewWrapper.bringToFront()
        val clockInImage = ImageView(activity)
        clockInImage.setImageResource(R.mipmap.icon_clockin)
        clockInImage.id = R.id.iv_clock_in
        clockInImage.visibility = View.GONE
        clockList.add(clockInImage)
        val clockParam = ConstraintLayout.LayoutParams(ConstraintLayout.LayoutParams.WRAP_CONTENT,ConstraintLayout.LayoutParams.WRAP_CONTENT)
        clockParam.startToStart = viewWrapper.id
        clockParam.topToTop = viewWrapper.id
        clockParam.topMargin = 200
        viewWrapper.addView(clockInImage,clockParam)
        //添加多个+1图片
        for (i in 0..9){
            val addOneImage = ImageView(activity)
            addOneImage.setImageResource(R.mipmap.icon_add_1)
            addOneImage.visibility = View.GONE
            val addOneParam = ConstraintLayout.LayoutParams(ConstraintLayout.LayoutParams.WRAP_CONTENT,ConstraintLayout.LayoutParams.WRAP_CONTENT)
            addOneParam.startToEnd = clockInImage.id
            addOneParam.leftMargin = -ScreenUtil.dip2px(activity,25f)
            addOneParam.bottomToBottom = viewWrapper.id
            addOneParam.bottomMargin = ScreenUtil.dip2px(activity,36f)
            viewWrapper.addView(addOneImage,addOneParam)
            addOneList.add(addOneImage)
        }

    }

    fun startAnimation(view :View){
        //添加表情动画
        val christmasView = ChristmasView(view.context)
        val id = Random.nextInt()+10000
        christmasView.id = id
        val rootView = activity.findViewById<ViewGroup>(Window.ID_ANDROID_CONTENT)
        val params = FrameLayout.LayoutParams(
            ScreenUtil.dip2px(activity,100f),
            ScreenUtil.dip2px(activity,200f)
        )
        val location = intArrayOf(0,0)
        view.getLocationOnScreen(location)
        params.topMargin = location[1] -  ScreenUtil.dip2px(activity,200f)
        params.leftMargin = location[0]- ScreenUtil.dip2px(activity,30f)
        rootView.addView(christmasView,params)
        christmasView.stopTimer()
        christmasView.setOnClick()
        christmasView.setOnPlayEndListener {
            rootView.removeView(christmasView)
        }

        //打卡+1 动画
        val clockImage = clockList[0]
        val addOneImage = addOneList[currentIndex]
        currentIndex++
        if (currentIndex == 10){
            currentIndex = 0
        }
        clockImage.visibility = View.VISIBLE
        addOneImage.visibility = View.VISIBLE
        clockImage.alpha = 1f
        addOneImage.alpha = 1f
        addOneImage.translationY = 0f
        addOneImage.scaleX = 0f
        addOneImage.scaleY = 0f

        val scaleAnimator = ObjectAnimator.ofFloat(0.3f,1f)
        scaleAnimator.addUpdateListener {
            addOneImage.scaleX = it.animatedValue as Float
            addOneImage.scaleY = it.animatedValue as Float
        }
        scaleAnimator.duration = duration

        val alphaAnimator = ObjectAnimator.ofFloat(1f,0f)
        alphaAnimator.addUpdateListener {
            clockImage.alpha = it.animatedValue as Float
            addOneImage.alpha = it.animatedValue as Float
        }
        alphaAnimator.duration = duration

        val transAnimator = ObjectAnimator.ofFloat(0f, transY)
        transAnimator.addUpdateListener {
            addOneImage.translationY = it.animatedValue as Float
        }
        transAnimator.duration = duration
        transAnimator.startDelay = 150
        transAnimator.addListener(object :AnimatorListenerAdapter(){
            override fun onAnimationEnd(animation: Animator) {
                super.onAnimationEnd(animation)
                addOneImage.alpha = 0f
                addOneImage.translationY = 0f
            }
        })

        scaleAnimator.start()
        alphaAnimator.start()
        transAnimator.start()
    }
}