package com.lcworld.haiwainet.ui.home.presenter;

import com.lcworld.haiwainet.ali.AdvertOutBean;
import com.lcworld.haiwainet.cache.LitePalUtils;
import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.home.model.OtherNewsModel;
import com.lcworld.haiwainet.ui.home.view.OtherNewsView;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;

import java.util.List;

import mvp.cn.rx.MvpRxPresenter;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */

public class OtherNewsPresenter extends MvpRxPresenter<OtherNewsModel, OtherNewsView> {


    public void queryOtherNews(int pageNum, String contentType, String columId) {
        queryOtherNews(pageNum, contentType, "", columId, "", "", null, null, null);
    }

    public void queryOtherNews(String mediaId, String mediaType, int pageNum, String contentType, String channelId, BaseSwitch baseSwitch) {
        queryOtherNews(pageNum, contentType, channelId, "", "", "", mediaId, mediaType, baseSwitch);
    }

    public void queryOtherNews(int pageNum, String contentType, String columnId, BaseSwitch baseSwitch) {
        queryOtherNews(pageNum, contentType, "", columnId, "", "", null, null, baseSwitch);
    }

    public void queryOtherNews(int pageNum, String contentType, String circleId, String sort, BaseSwitch baseSwitch) {
        queryOtherNews(pageNum, contentType, "", "", circleId, sort, null, null, baseSwitch);
    }

    public void queryOtherNews(int pageNum, String contentType, String channelId, String columnId, String circleId, String sort, String mediaId, String mediaType, BaseSwitch baseSwitch) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            getView().dismissProgressDialog();
            getView().stopRefresh();
            return;
        }

        getModel().queryOtherNews(pageNum, contentType, channelId, columnId, "", circleId, sort, mediaId, mediaType, baseSwitch).subscribe(new RxSubscriberCallBack<BaseSearchResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
                getView().stopRefresh();
            }

            @Override
            public void onSuccess(BaseSearchResponse mResponse) {
                if (getView() == null) {
                    return;
                }
                getView().stopRefresh();
                List<BaseSearchBean> data = mResponse.getData();
                if (pageNum == 1 && data != null && data.size() > 0 && StringUtil.isNotNull(channelId)) {
                    LitePalUtils.getInstance().saveOtherNewsCache(mResponse, channelId);
                }
                getView().setData(data);
            }
        });
    }

    public void queryHotCircle(int pageNum, String relatedCircleId, String sort, BaseSwitch baseSwitch) {
        if (!getView().nbtstat()) {
            getView().dismissProgressDialog();
            getView().stopRefresh();
            return;
        }

        getModel().queryHotCircle(pageNum, relatedCircleId, sort, baseSwitch).subscribe(new RxSubscriberCallBack<BaseSearchResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
                getView().stopRefresh();
            }

            @Override
            public void onSuccess(BaseSearchResponse mResponse) {
                if (getView() != null) {
                    getView().stopRefresh();
                    getView().setData(mResponse.getData());
                }

            }
        });
    }

    public void advertOut(String advertOut) {
        getModel().advertOut(advertOut).subscribe(new RxSubscriberCallBack<BaseDataResponse<AdvertOutBean>>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
            }

            @Override
            public void onSuccess(BaseDataResponse<AdvertOutBean> mResponse) {
                if (getView() != null && mResponse.getData() != null) {
                    getView().setAdvertOut(mResponse.getData());
                }

            }
        });
    }

    /**
     * 获取我的
     *
     * @param pageNum
     */
    public void getMySmallVideo(int pageNum, String contentType) {
        if (!getView().nbtstat()) {
            getView().dismissProgressDialog();
            getView().stopRefresh();
            return;
        }

        getModel().queryMySmallVideo(pageNum, contentType).subscribe(new RxSubscriberCallBack<BaseSearchResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
                getView().stopRefresh();
            }

            @Override
            public void onSuccess(BaseSearchResponse mResponse) {
                if (getView() == null) {
                    return;
                }
                getView().stopRefresh();
                getView().setData(mResponse.getData());
            }
        });
    }
}
