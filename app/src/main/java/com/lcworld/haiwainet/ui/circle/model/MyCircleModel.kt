package com.lcworld.haiwainet.ui.circle.model

import com.lcworld.haiwainet.framework.network.BaseDataResponse
import com.lcworld.haiwainet.framework.network.BaseResponse
import com.lcworld.haiwainet.ui.circle.bean.CircleBean
import mvp.cn.rx.MvpModel
import rx.Observable

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
interface MyCircleModel : MvpModel {
    /**
     * 获取我喜欢的圈子
     */
    fun getMyCircle(pageNo: Int,pageSize:Int): Observable<BaseDataResponse<List<CircleBean>>>?
}