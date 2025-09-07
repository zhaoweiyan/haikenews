package com.lcworld.haiwainet.ui.circle.model

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse
import rx.Observable

class CommonImpl : CommonModel {

    override fun getCircleRelate(
        current: Int,
        size: Int,
        type: Int,
        isTop: Int,
        sort: String?,
        contentType: String?,
        circleId: String?,
    ): Observable<BaseSearchResponse>? {
        return RetrofitUtils.getBaseAppInstance().getCircleRelate(
            current,
            size,
            type,
            isTop,
            sort,
            contentType,
            circleId
        ) as Observable<BaseSearchResponse>?
    }


}