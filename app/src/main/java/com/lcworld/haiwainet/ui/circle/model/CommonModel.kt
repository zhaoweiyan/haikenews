package com.lcworld.haiwainet.ui.circle.model

import com.lcworld.haiwainet.framework.network.BaseDataResponse
import com.lcworld.haiwainet.ui.circle.bean.CircleBean
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse
import mvp.cn.rx.MvpModel
import rx.Observable

interface CommonModel : MvpModel {
    fun getCircleRelate(
        current: Int,
        size: Int,
        type: Int,
        isTop: Int,
        sort: String?,
        contentType: String?,
        circleId: String?,
    ): Observable<BaseSearchResponse>?

}