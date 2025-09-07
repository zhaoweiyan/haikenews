package com.lcworld.haiwainet.ui.circle.model

import com.lcworld.haiwainet.framework.network.BaseDataResponse
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils
import com.lcworld.haiwainet.ui.circle.bean.CircleBean
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse
import rx.Observable

class MyCircleNewsImpl : MyCircleNewsModel,MyCircleImpl() {

    override fun getHotCircle(pageNo: Int,pageSize:Int): Observable<BaseDataResponse<List<CircleBean>>>? {
        return RetrofitUtils.getBaseAppInstance().getHotCircle(pageNo,pageSize) as Observable<BaseDataResponse<List<CircleBean>>>?
    }
    override fun getAllCircleNews(pageNo: Int,pageSize:Int): Observable<BaseDataResponse<List<CircleBean>>>? {
        return RetrofitUtils.getBaseAppInstance().getAllCircleNews(pageNo,pageSize) as Observable<BaseDataResponse<List<CircleBean>>>?
    }

    override fun getCircleLike(
        current: Int,
        size: Int,
        type: Int,
        sort: String?,
        contentType: String?
    ): Observable<BaseSearchResponse>? {
        return RetrofitUtils.getBaseAppInstance().getCircleLike(
            current,
            size,
            type,
            sort,
            contentType,
        ) as Observable<BaseSearchResponse>?
    }


}