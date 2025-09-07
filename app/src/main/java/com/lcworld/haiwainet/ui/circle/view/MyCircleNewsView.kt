package com.lcworld.haiwainet.ui.circle.view

import com.lcworld.haiwainet.ui.circle.bean.CircleBean
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean
import mvp.cn.common.MvpView

interface MyCircleNewsView :MyCircleView {

    fun getAllCircleNewsSucc(circleBean: List<CircleBean>)
    fun getAllCircleNewsFail()
    fun getHotCircleSucc(circleBean: List<CircleBean>)
    fun getHotCircleFail()

    fun getCircleLikeSucc(circleList: List<BaseSearchBean>)
    fun getCircleLikeFail()
}