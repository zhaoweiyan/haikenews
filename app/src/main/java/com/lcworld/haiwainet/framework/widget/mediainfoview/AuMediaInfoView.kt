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

class AuMediaInfoView : MediaInfoView {
    constructor(context: Context?) : super(context) {}
    constructor(context: Context?, attrs: AttributeSet?) : super(context, attrs) {}
    constructor(context: Context?, attrs: AttributeSet?, defStyle: Int) : super(
        context,
        attrs,
        defStyle
    ) {
    }
    var ivAttention: ImageView? = null
    var rl_avator: RelativeLayout? = null

    init {
        val creatView = creatView
        ivAttention = creatView.findViewById(R.id.iv_attention)
        rl_avator = creatView.findViewById(R.id.rl_avator)
    }

    override fun getCreatView(): View {
        return LayoutInflater.from(context).inflate(R.layout.audio_media_info_view, this, true)
    }

    override fun setFont() {

    }

    override fun setAttentionView(baseSearchBean: BaseSearchBean?) {
        StringUtil.setMediaAndVIP(baseSearchBean, iv_media, tv_media_name, null,iv_vip, ivAttention,rl_avator)
    }

    fun getAttentionView():ImageView?{
        return ivAttention
    }
}