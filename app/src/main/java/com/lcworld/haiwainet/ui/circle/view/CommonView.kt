package com.lcworld.haiwainet.ui.circle.view

import com.lcworld.haiwainet.ui.circle.bean.CircleBean
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean
import mvp.cn.common.MvpView

interface CommonView : MvpView {

    fun loadDataFail()
    fun loadDataSuccess(circleList: List<BaseSearchBean>)

}