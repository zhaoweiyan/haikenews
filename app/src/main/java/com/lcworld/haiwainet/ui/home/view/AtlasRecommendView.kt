package com.lcworld.haiwainet.ui.home.view

import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean
import mvp.cn.common.MvpView

interface AtlasRecommendView : MvpView {
    fun setData(data: MutableList<BaseSearchBean>)
    fun onError()
}