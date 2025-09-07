package com.lcworld.haiwainet.ui.circle.model

import com.lcworld.haiwainet.framework.network.BaseDataResponse
import com.lcworld.haiwainet.framework.network.BaseResponse
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils
import com.lcworld.haiwainet.ui.circle.bean.CircleBean
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse
import rx.Observable

open class MyCircleImpl : MyCircleModel {
    override fun getMyCircle(pageNo: Int,pageSize:Int): Observable<BaseDataResponse<List<CircleBean>>>? {
        return RetrofitUtils.getBaseAppInstance().getMyCircle(pageNo,pageSize) as Observable<BaseDataResponse<List<CircleBean>>>?
    }

}