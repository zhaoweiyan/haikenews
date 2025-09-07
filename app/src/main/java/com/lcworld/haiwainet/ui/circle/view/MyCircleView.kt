package com.lcworld.haiwainet.ui.circle.view

import com.lcworld.haiwainet.ui.circle.bean.CircleBean
import mvp.cn.common.DoClickRefreshMvpView
import mvp.cn.common.MvpView

interface MyCircleView : DoClickRefreshMvpView {
    fun getMyCircleSucc(circleBean: List<CircleBean>)
    fun getMyCircleFail()
}