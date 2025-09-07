package com.lcworld.haiwainet.ui.home.modelimpl

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils
import com.lcworld.haiwainet.ui.home.model.AtlasRecommendModel
import rx.Observable

class AtlasRecommendImpl : AtlasRecommendModel {
    override fun getData(contentType: String, contentCode: String,  size: Int): Observable<*>? {
        return RetrofitUtils.getBaseAppInstance().getRecommendAtlasOrVideoData(contentType, contentCode,  size)
    }
}