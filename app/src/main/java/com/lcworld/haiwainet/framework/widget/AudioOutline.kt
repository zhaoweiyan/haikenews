package com.lcworld.haiwainet.framework.widget

import android.content.Context
import android.util.AttributeSet
import android.widget.LinearLayout
import butterknife.ButterKnife

/**
 * 本来为了解决点击音频控件，挂件就收缩的问题
 * 但是目前没有找到方法，暂时这个自定义先放这里
 */
class AudioOutline @JvmOverloads constructor(context: Context, attrs: AttributeSet? = null) : LinearLayout(context,attrs) {
    init {
    }
}