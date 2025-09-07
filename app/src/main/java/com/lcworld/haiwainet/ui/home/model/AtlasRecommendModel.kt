package com.lcworld.haiwainet.ui.home.model

import mvp.cn.rx.MvpModel
import rx.Observable

interface AtlasRecommendModel : MvpModel {
    fun getData(contentType: String, contentCode: String,  size: Int): Observable<*>?
}