package com.lcworld.haiwainet.ui.video.model;

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;

import rx.Observable;

public class SmallVideoImpl implements SmallVideoModel {
    @Override
    public Observable smallVideo(String mid) {
        Observable observer = RetrofitUtils.getBaseAppInstance().smallVideoDetail(mid);
        return observer;
    }
}
