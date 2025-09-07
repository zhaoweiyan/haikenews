package com.lcworld.haiwainet.framework.widget

import android.content.Context
import android.util.AttributeSet
import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.lcworld.haiwainet.R

/**
 * @description:
 * @author: wangchao
 * @createTime :2023/12/27
 */
class MaxHeightRecyclerView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = R.attr.recyclerViewStyle
) : RecyclerView(context, attrs, defStyleAttr) {
    var maxHeight: Int = 0

    override fun onMeasure(widthSpec: Int, heightSpec: Int) {
        if (maxHeight > 0){
            val newHeightSpec = MeasureSpec.makeMeasureSpec(maxHeight,MeasureSpec.AT_MOST)
            super.onMeasure(widthSpec, newHeightSpec)
        }else{
            super.onMeasure(widthSpec, heightSpec)
        }

    }
}