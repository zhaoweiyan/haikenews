package com.lcworld.haiwainet.framework.widget.video

import android.content.Context
import android.graphics.drawable.ColorDrawable
import android.view.*
import android.widget.PopupWindow
import android.widget.TextView
import butterknife.BindView
import butterknife.ButterKnife
import butterknife.OnClick
import cn.qqtheme.framework.util.ScreenUtils
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.framework.util.StringUtil
import com.lcworld.haiwainet.framework.widget.itface.IitemClick
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean

class AudioSpeedPopW(mContext: Context?) : PopupWindow(mContext) {

    private var itemClick: IitemClick? = null

    @JvmField
    @BindView(R.id.pop_speed_2)
    var popSpeed2: TextView? = null

    @JvmField
    @BindView(R.id.pop_speed_1_5)
    var popSpeed1_5: TextView? = null

    @JvmField
    @BindView(R.id.pop_speed_1_25)
    var popSpeed1_25: TextView? = null

    @JvmField
    @BindView(R.id.pop_speed_1)
    var popSpeed1: TextView? = null

    @JvmField
    @BindView(R.id.pop_speed_0_75)
    var popSpeed0_75: TextView? = null

    @JvmField
    @BindView(R.id.pop_speed_0_5)
    var popSpeed0_5: TextView? = null
    @JvmField
    @BindView(R.id.tv_detail)
    var tvDetail: TextView? = null


    val mContext = mContext
    private var speedChangeListener: SpeedChangeListener? = null

    init {
        val poView = LayoutInflater.from(mContext).inflate(R.layout.popup_audio_speed, null)
        ButterKnife.bind(this, poView)
        this.contentView = poView
        StringUtil.setViewGray(poView)
        this.width = ViewGroup.LayoutParams.MATCH_PARENT
        this.height = (ScreenUtils.heightPixels(mContext) * 0.5f).toInt()
        this.isFocusable = true
        this.animationStyle = R.style.AnimBottom
        val dw = ColorDrawable(
            mContext!!.resources.getColor(R.color.transparent)
        )
        setBackgroundDrawable(dw)
        softInputMode = WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE
        StringUtil.setTypeFaceBold(tvDetail,mContext)
    }


    fun show(view: View) {
        showAtLocation(view, Gravity.BOTTOM, 0, 0)
    }

    fun setOnItemClick(itemClick: IitemClick) {
        this.itemClick = itemClick
    }

    @OnClick(
        R.id.iv_close, R.id.pop_speed_2, R.id.pop_speed_1_5,
        R.id.pop_speed_1_25, R.id.pop_speed_1, R.id.pop_speed_0_75, R.id.pop_speed_0_5
    )
    fun click(view: View) {
        when (view.id) {
            R.id.iv_close -> dismiss()
            R.id.pop_speed_2 -> setSpeedChange(popSpeed2, 2f)
            R.id.pop_speed_1_5 -> setSpeedChange(popSpeed1_5, 1.5f)
            R.id.pop_speed_1_25 -> setSpeedChange(popSpeed1_25, 1.25f)
            R.id.pop_speed_1 -> setSpeedChange(popSpeed1, 1f)
            R.id.pop_speed_0_75 -> setSpeedChange(popSpeed0_75, 0.75f)
            R.id.pop_speed_0_5 -> setSpeedChange(popSpeed0_5, 0.5f)
        }
    }

    private fun setSpeedColor(selectText: TextView?, speed: Float) {
        mContext?.resources?.getColor(R.color.color_202437)
            ?.let { popSpeed2?.setTextColor(it) }
        mContext?.resources?.getColor(R.color.color_202437)
            ?.let { popSpeed1_5?.setTextColor(it) }
        mContext?.resources?.getColor(R.color.color_202437)
            ?.let { popSpeed1_25?.setTextColor(it) }
        mContext?.resources?.getColor(R.color.color_202437)
            ?.let { popSpeed1?.setTextColor(it) }
        mContext?.resources?.getColor(R.color.color_202437)
            ?.let { popSpeed0_75?.setTextColor(it) }
        mContext?.resources?.getColor(R.color.color_202437)
            ?.let { popSpeed0_5?.setTextColor(it) }
        mContext?.resources?.getColor(R.color.color_F0454C)
            ?.let { selectText?.setTextColor(it) }

    }

    fun setSpeedChange(selectText: TextView?, speed: Float) {
        setSpeedColor(selectText,speed)
        speedChangeListener?.speedChange(speed)
        dismiss()
    }


    fun initSpeed(){
        setSpeedColor(popSpeed1, 1f)
    }

    interface SpeedChangeListener {
        fun speedChange(speed: Float)
    }

    fun setSpeedChangeListener(speedChangeListener: SpeedChangeListener) {
        this.speedChangeListener = speedChangeListener
    }

}