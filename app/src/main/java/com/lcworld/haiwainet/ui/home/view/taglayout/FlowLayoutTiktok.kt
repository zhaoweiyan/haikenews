package com.lcworld.haiwainet.ui.home.view.taglayout

import android.content.Context
import android.util.AttributeSet
import android.view.ViewGroup
import android.widget.LinearLayout.LayoutParams
import androidx.annotation.DimenRes
import androidx.core.view.ViewCompat
import com.lcworld.haiwainet.framework.util.ScreenUtil
import xyz.doikki.videoplayer.util.PlayerUtils
import java.lang.Integer.max

class FlowLayoutTiktok @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0
) : ViewGroup(context, attrs, defStyleAttr) {

    private val horizontalSpacing = ScreenUtil.dip2px(context,8f) // 定义水平间隔为8dp，转换为像素值
    private val verticalSpacing = ScreenUtil.dip2px(context,8f) // 定义垂直间隔（每行之间的间隔）为8dp，转换为像素值

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val widthMode = MeasureSpec.getMode(widthMeasureSpec)
        val widthSize = MeasureSpec.getSize(widthMeasureSpec)
        val heightMode = MeasureSpec.getMode(heightMeasureSpec)
        val heightSize = MeasureSpec.getSize(heightMeasureSpec)

        var lineWidth = 0
        var lineHeight = 0
        var totalHeight = 0

        val count = childCount
        for (i in 0 until count) {
            val child = getChildAt(i)
            measureChild(child, widthMeasureSpec, heightMeasureSpec)
            val lp = child.layoutParams as MarginLayoutParams

            val childWidth = child.measuredWidth + lp.leftMargin + lp.rightMargin + horizontalSpacing
            val childHeight = child.measuredHeight + lp.topMargin + lp.bottomMargin

            if (lineWidth + childWidth > widthSize - paddingRight - paddingLeft) {
                // 考虑内边距对换行判断的影响，添加垂直间隔到总高度
                totalHeight += lineHeight + verticalSpacing
                lineWidth = childWidth
                lineHeight = childHeight
            } else {
                lineWidth += childWidth
                lineHeight = max(lineHeight, childHeight)
            }

            if (i == count - 1) {
                // 最后一行不需要添加垂直间隔
                totalHeight += lineHeight
            }
        }

        setMeasuredDimension(
            if (widthMode == MeasureSpec.EXACTLY) widthSize else lineWidth,
            if (heightMode == MeasureSpec.EXACTLY) heightSize else totalHeight
        )
    }

    override fun onLayout(changed: Boolean, l: Int, t: Int, r: Int, b: Int) {
        var lineWidth = 0
        var lineHeight = 0
        var left = 0
        var top = 0

        val count = childCount
        for (i in 0 until count) {
            val child = getChildAt(i)
            val lp = child.layoutParams as MarginLayoutParams

            val childWidth = child.measuredWidth + lp.leftMargin + lp.rightMargin + horizontalSpacing
            val childHeight = child.measuredHeight + lp.topMargin + lp.bottomMargin

            if (lineWidth + childWidth > width - paddingRight - paddingLeft) {
                // 考虑父布局的左右内边距对换行的影响，添加垂直间隔到下一行的起始top位置
                left = paddingLeft
                top += lineHeight + verticalSpacing
                lineWidth = childWidth
                lineHeight = childHeight
            } else {
                lineWidth += childWidth
                lineHeight = max(lineHeight, childHeight)
            }

            val childLeft = left + lp.leftMargin
            val childTop = top + lp.topMargin
            val childRight = childLeft + child.measuredWidth
            val childBottom = childTop + child.measuredHeight
            child.layout(childLeft, childTop, childRight, childBottom)

            left += childWidth
        }
    }

    override fun generateLayoutParams(attrs: AttributeSet?): LayoutParams {
        val marginLayoutParams = MarginLayoutParams(context, attrs)
        // 设置默认的外边距值，可根据实际需求调整
        marginLayoutParams.setMargins(0, 0, 0, 0)
        return marginLayoutParams
    }
}