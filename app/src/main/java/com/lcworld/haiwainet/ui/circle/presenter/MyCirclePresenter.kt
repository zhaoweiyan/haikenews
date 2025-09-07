package com.lcworld.haiwainet.ui.circle.presenter

import com.lcworld.haiwainet.ui.circle.model.CommonModel
import com.lcworld.haiwainet.ui.circle.model.MyCircleModel
import com.lcworld.haiwainet.ui.circle.view.CommonView
import com.lcworld.haiwainet.ui.circle.view.MyCircleView
import mvp.cn.common.MvpPresenter
import mvp.cn.rx.MvpRxPresenter

class MyCirclePresenter : MvpRxPresenter<MyCircleModel, MyCircleView>() {

    fun getMyCircle(pageNo: Int, pageSize: Int) {
            model.getMyCircle(pageNo,pageSize)
    }
}