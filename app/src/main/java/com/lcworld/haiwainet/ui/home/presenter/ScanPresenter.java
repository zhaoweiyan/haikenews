package com.lcworld.haiwainet.ui.home.presenter;

import com.lcworld.haiwainet.ui.home.bean.ScanLoginBean;
import com.lcworld.haiwainet.ui.home.model.ScanModel;
import com.lcworld.haiwainet.ui.home.view.ScanView;

import mvp.cn.rx.MvpRxPresenter;
import rx.Subscriber;

public class ScanPresenter extends MvpRxPresenter<ScanModel, ScanView> {

    public void getMediaMember(long pgcId) {
        if (getView() == null) {
            return;
        }
        getModel().getMediaMember(pgcId).subscribe(new Subscriber<ScanLoginBean>() {
            @Override
            public void onCompleted() {
                if (getView() == null) {
                    return;
                }
            }

            @Override
            public void onError(Throwable e) {
                if (getView() == null) {
                    return;
                }
                getView().getMediaMemberFail();
            }

            @Override
            public void onNext(ScanLoginBean mResponse) {
                if (getView() == null) {
                    return;
                }
                if (mResponse == null) {
                    return;
                }
                getView().getMediaMemberSuccess(mResponse);
            }
        });
    }
}
