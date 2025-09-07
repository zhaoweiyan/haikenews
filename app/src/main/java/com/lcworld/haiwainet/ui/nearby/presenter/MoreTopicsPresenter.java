package com.lcworld.haiwainet.ui.nearby.presenter;

import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.ui.home.response.NewsResponse;
import com.lcworld.haiwainet.ui.nearby.model.MoreTopicsModel;
import com.lcworld.haiwainet.ui.nearby.view.MoreTopicsView;

import mvp.cn.rx.MvpRxPresenter;
import rx.Subscriber;

/**
 * Created by 李振强 on 2018/7/30.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public class MoreTopicsPresenter extends MvpRxPresenter<MoreTopicsModel,MoreTopicsView> {
    public void nearByNews(double longtitude,double latitude,String topLeftLon, String topLeftLat, String bottomRightLon,String bottomRightLat,int currentPage,int dayTime,String memberid) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            getView().dismissProgressDialog();
            getView().stopRefresh();
            return;
        }
//        NewsResponse mResponse = new Gson().fromJson(TempStr.otherstr,NewsResponse.class);
        getModel().nearByNews(longtitude,latitude,topLeftLon,topLeftLat,bottomRightLon,bottomRightLat,currentPage,dayTime,memberid).subscribe(new Subscriber<NewsResponse>() {
            @Override
            public void onCompleted() {
                if (getView() == null) {
                    return;
                }
                getView().dismissProgressDialog();
                getView().stopRefresh();
            }

            @Override
            public void onError(Throwable e) {
                LogUtils.d("接口异常" + e);
                if (getView() == null) {
                    return;
                }
                getView().dismissProgressDialog();
                getView().stopRefresh();

            }

            @Override
            public void onNext(NewsResponse mResponse) {
                if (getView() == null) {
                    return;
                }
                if (mResponse == null) {
                    getView().stopRefresh();
                    return;
                }
                if (mResponse.getStatus() !=200) {
                    getView().showToast(mResponse.getMessage());
                    getView().stopRefresh();
                    return;
                }

                getView().setData(mResponse.getData());

            }
        });
//        getView().setData(mResponse.getData());
    }

}
