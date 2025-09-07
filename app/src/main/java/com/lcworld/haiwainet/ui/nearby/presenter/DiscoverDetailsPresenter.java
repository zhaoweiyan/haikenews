package com.lcworld.haiwainet.ui.nearby.presenter;

import android.content.Context;

import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.ui.nearby.model.DiscoverModel;
import com.lcworld.haiwainet.ui.nearby.view.DiscoverView;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;

import mvp.cn.rx.MvpRxPresenter;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 附近的人
 */

public class DiscoverDetailsPresenter extends MvpRxPresenter<DiscoverModel, DiscoverView> {


    public void queryAllType(Context context, int pageNum, String contentType, String columnId, String word, String circleId, String sort, String ids, String templateType, BaseSwitch baseSwitch) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getModel().queryAllType(context, pageNum, contentType, columnId, word, circleId, sort, ids, templateType, baseSwitch).subscribe(new RxSubscriberCallBack<BaseSearchResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() != null) {
                    getView().dismissProgressDialog();
                }
            }

            @Override
            public void onSuccess(BaseSearchResponse baseSearchResponse) {
                if (getView() == null) {
                    return;
                }
                if (getView() != null) {
                    getView().dismissProgressDialog();
                }
                getView().setDetailsData(baseSearchResponse);
            }

        });
    }
}
