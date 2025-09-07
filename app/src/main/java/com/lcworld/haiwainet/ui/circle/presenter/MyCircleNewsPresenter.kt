package com.lcworld.haiwainet.ui.circle.presenter

import com.lcworld.haiwainet.framework.network.BaseDataResponse
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack
import com.lcworld.haiwainet.framework.util.LogUtils
import com.lcworld.haiwainet.ui.circle.bean.CircleBean
import com.lcworld.haiwainet.ui.circle.model.CommonModel
import com.lcworld.haiwainet.ui.circle.model.MyCircleNewsModel
import com.lcworld.haiwainet.ui.circle.view.CommonView
import com.lcworld.haiwainet.ui.circle.view.MyCircleNewsView
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse
import mvp.cn.rx.MvpRxPresenter

class MyCircleNewsPresenter : MvpRxPresenter<MyCircleNewsModel, MyCircleNewsView>() {

    /**
     * 我的圈子只有一条
     */
    fun getMyCircle(pageNo: Int) {
        if (!view?.nbtstat()!!) return
        model.getMyCircle(pageNo, 1)
            ?.subscribe(object : RxSubscriberCallBack<BaseDataResponse<List<CircleBean>>>(view) {

                override fun onFailed(message: String?) {
                    view?.getMyCircleFail()
                }

                override fun onSuccess(t: BaseDataResponse<List<CircleBean>>?) {
                    t?.let { view?.getMyCircleSucc(it.data) }
                }

            })
    }

    /**
     * 热门圈子最多三条
     * 传3条返回5条，是因为中台要设置固定值，所以先这么用吧，不需要纠结
     */
    fun getHotCircle(pageNo: Int) {
        if (!view?.nbtstat()!!) return
        model.getHotCircle(pageNo, 3)
            ?.subscribe(object : RxSubscriberCallBack<BaseDataResponse<List<CircleBean>>>(view) {

                override fun onFailed(message: String?) {
                    view?.getHotCircleFail()
                }

                override fun onSuccess(t: BaseDataResponse<List<CircleBean>>?) {
                    t?.let { view?.getHotCircleSucc(it.data) }
                }

            })
    }
    /**
     * 全部圈子
     */
    fun getAllCircle(pageNo: Int) {
        if (!view?.nbtstat()!!) return
        model.getAllCircleNews(pageNo, 10)
            ?.subscribe(object : RxSubscriberCallBack<BaseDataResponse<List<CircleBean>>>(view) {

                override fun onFailed(message: String?) {
                    view?.getAllCircleNewsFail()
                }

                override fun onSuccess(t: BaseDataResponse<List<CircleBean>>?) {
                    t?.let { view?.getAllCircleNewsSucc(it.data) }
                }

            })
    }

    fun getCircleLike( current: Int,
                       size: Int,
                       type: Int,
                       sort: String?,
                       contentType: String?) {
        if (!view?.nbtstat()!!) return
        model.getCircleLike(current, size,type,sort,contentType)
            ?.subscribe(object : RxSubscriberCallBack<BaseSearchResponse>(view) {

                override fun onFailed(message: String?) {
                    view?.getCircleLikeFail()
                }

                override fun onSuccess(t: BaseSearchResponse?) {
                    t?.let { view?.getCircleLikeSucc(it.data) }
                }

            })
    }
}

