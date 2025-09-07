package com.lcworld.haiwainet.ui.circle.model

import com.lcworld.haiwainet.framework.network.BaseDataResponse
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils
import com.lcworld.haiwainet.ui.circle.bean.CircleBean
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse
import mvp.cn.rx.MvpModel
import rx.Observable

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
interface MyCircleNewsModel : MyCircleModel {

    fun getHotCircle(pageNo: Int,pageSize:Int): Observable<BaseDataResponse<List<CircleBean>>>?
    fun getAllCircleNews(pageNo: Int,pageSize:Int): Observable<BaseDataResponse<List<CircleBean>>>?

    fun getCircleLike(  current: Int,
                        size: Int,
                        type: Int,
                        sort: String?,
                        contentType: String?): Observable<BaseSearchResponse>?
}