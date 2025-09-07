package com.lcworld.haiwainet.ui.home.presenter;

import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.ui.home.bean.AdResponse;
import com.lcworld.haiwainet.ui.home.bean.ChildChannelResponse;
import com.lcworld.haiwainet.ui.home.model.StudyAbroadModel;
import com.lcworld.haiwainet.ui.home.view.StudyAbroadView;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;

import java.util.List;

import mvp.cn.rx.MvpRxPresenter;

public class StudyAbroadPresenter extends MvpRxPresenter<StudyAbroadModel, StudyAbroadView> {
    public void queryData(int pageNum, String contentType, String channelId, String columnId) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            getView().dismissProgressDialog();
            getView().stopRefresh();
            return;
        }
        BaseSwitch baseSwitch = new BaseSwitch();
        baseSwitch.setAllTrue();
        getModel().queryOtherNews(pageNum, contentType, channelId, columnId, baseSwitch).subscribe(new RxSubscriberCallBack<BaseSearchResponse>(getView()) {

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
                getView().setData(data);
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
        getModel().ad(5).subscribe(new RxSubscriberCallBack<AdResponse>(getView()) {

            @Override
            public void onFailed(String message) {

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

    public void childChannel(String channelCode) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getModel().childChannel(channelCode).subscribe(new RxSubscriberCallBack<ChildChannelResponse>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(ChildChannelResponse mResponse) {
                if (getView() == null) {
                    return;
                }
                if (mResponse != null) {
                    getView().setChildChannel(mResponse.getData());
                }
            }
        });
    }

    public void queryMoocs(String columnId) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        BaseSwitch baseSwitch = new BaseSwitch();
        baseSwitch.setAllTrue();
        getModel().queryOtherNews(1, Constants.TYPE_VIDEO, "", columnId, baseSwitch).subscribe(new RxSubscriberCallBack<BaseSearchResponse>(getView()) {

            @Override
            public void onFailed(String message) {
            }

            @Override
            public void onSuccess(BaseSearchResponse mResponse) {
                if (getView() == null) {
                    return;
                }
                List<BaseSearchBean> data = mResponse.getData();
                getView().setMoocsData(data);
            }
        });
    }

}
