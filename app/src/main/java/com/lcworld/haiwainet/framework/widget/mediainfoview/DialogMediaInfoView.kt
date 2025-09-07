package com.lcworld.haiwainet.framework.widget.mediainfoview

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.widget.ImageView
import android.widget.RelativeLayout
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.framework.util.StringUtil
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean

class DialogMediaInfoView : MediaInfoView {
    constructor(context: Context?) : super(context) {}
    constructor(context: Context?, attrs: AttributeSet?) : super(context, attrs) {}
    constructor(context: Context?, attrs: AttributeSet?, defStyle: Int) : super(
        context,
        attrs,
        defStyle
    ) {
    }

    override fun getCreatView(): View {
        return LayoutInflater.from(context).inflate(R.layout.dialog_media_info_view, this, true)
    }

}