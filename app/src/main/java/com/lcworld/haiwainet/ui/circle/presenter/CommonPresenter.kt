package com.lcworld.haiwainet.ui.circle.presenter

import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack
import com.lcworld.haiwainet.ui.circle.model.CommonModel
import com.lcworld.haiwainet.ui.circle.view.CommonView
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse
import mvp.cn.rx.MvpRxPresenter

class CommonPresenter:MvpRxPresenter<CommonModel, CommonView>(){

    /**
     * 圈子详情
     */
    fun getCircleRelate(
        current: Int,
        size: Int,
        type: Int,
        isTop: Int,
        sort: String,
        contentType: String,
        circleId: String,
    ) {
        view?.showProgressDialog()
        model.getCircleRelate(current, size, type, isTop, sort, contentType, circleId)
            ?.subscribe(object : RxSubscriberCallBack<BaseSearchResponse>(
                view
            ) {
                override fun onFailed(message: String) {
                    if (view != null) view!!.loadDataFail()
                }
                override fun onSuccess(mResponse: BaseSearchResponse) {
                    if (view == null) {
                        return
                    }
                    if (mResponse?.data == null) {
                        view?.loadDataFail()
                    } else {
                        val baseSearchBeanList = mResponse?.data
                        baseSearchBeanList?.let { view?.loadDataSuccess(it) }
                    }
                }
            })
    }

}

