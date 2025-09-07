package com.lcworld.haiwainet.ui.home.presenter

import com.lcworld.haiwainet.ui.home.model.AtlasRecommendModel
import com.lcworld.haiwainet.ui.home.view.AtlasRecommendView
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse
import mvp.cn.rx.MvpRxPresenter
import rx.Subscriber

class AtlasRecommendPresenter : MvpRxPresenter<AtlasRecommendModel, AtlasRecommendView>() {
    fun getRecommend(contentType: String, contentCode: String) {
        model?.getData(contentType, contentCode, 6)?.subscribe(object : Subscriber<Any?>() {
            override fun onCompleted() {
            }

            override fun onError(e: Throwable?) {
                view?.onError()
            }

            override fun onNext(t: Any?) {
                val data = t as BaseSearchResponse
                view?.setData(data.data)
            }

        })
    }
}