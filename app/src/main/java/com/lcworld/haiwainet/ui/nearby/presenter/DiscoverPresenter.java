package com.lcworld.haiwainet.ui.nearby.presenter;

import android.content.Context;

import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.home.bean.AdResponse;
import com.lcworld.haiwainet.ui.home.bean.ChildChannelResponse;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdVertBean;
import com.lcworld.haiwainet.ui.nearby.model.DiscoverModel;
import com.lcworld.haiwainet.ui.nearby.view.DiscoverBannerView;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;

import java.util.List;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 附近的人
 */

public class DiscoverPresenter extends BasePresenter<DiscoverModel, DiscoverBannerView> {

    @Override
    protected void onViewDestroy() {

    }

    public void queryAllType(Context context, int pageNum, String contentType, String columnId, String word, String circleId, String sort, String ids, String templateType, BaseSwitch baseSwitch) {
        if (!getView().nbtstat()) {
            return;
        }
        model.queryAllType(context, pageNum, contentType, columnId, word, circleId, sort, ids, templateType, baseSwitch).subscribe(new RxSubscriberCallBack<BaseSearchResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
                getView().stopRefresh();
            }

            @Override
            public void onSuccess(BaseSearchResponse baseSearchResponse) {
                if (getView() == null) {
                    return;
                }
                getView().setDetailsData(baseSearchResponse);
            }

        });
    }

    public void banner() {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        model.ad(65).subscribe(new RxSubscriberCallBack<AdResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
                getView().setAdDataFail();
            }

            @Override
            public void onSuccess(AdResponse mResponse) {
                if (getView() == null) {
                    return;
                }
                getView().setAdData(mResponse.getData());
            }
        });
    }

    public void getAdVert(int id) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        model.getAdVert(id).subscribe(new RxSubscriberCallBack<BaseDataResponse<AdVertBean>>(getView()) {
            @Override
            public void onFailed(String message) {
                getView().setAdVertDataFail();
            }

            @Override
            public void onSuccess(BaseDataResponse<AdVertBean> baseResponse) {
                getView().setAdVertData(baseResponse.getData());
            }
        });
    }
}
