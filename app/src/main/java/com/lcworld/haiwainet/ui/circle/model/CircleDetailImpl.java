package com.lcworld.haiwainet.ui.circle.model;

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;

import rx.Observable;

public class CircleDetailImpl implements CircleDetailModel {

    @Override
    public Observable getCircleDetail(String circleId) {
        Observable observer = RetrofitUtils.getBaseAppInstance().getCircleDetail(circleId);
        return observer;
    }

    @Override
    public Observable joinCircle(String circleId,String followType) {
        Observable observer = RetrofitUtils.getBaseAppInstance().joinCircle(circleId,followType);
        return observer;
    }
}
