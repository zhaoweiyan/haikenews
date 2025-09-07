package com.lcworld.haiwainet.ui.main.modelimpl;

import android.content.Context;

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.main.model.MainModle;

import rx.Observable;

/**
 * Created by JokerWan on 2018/6/5.
 * WeChat: wjc398556712
 * Function:
 */
public class Mainlmpl implements MainModle {

    @Override
    public Observable visitorLogin(Context mContext) {
        return RetrofitUtils.visitorLogin(mContext);
    }
    @Override
    public Observable getProductProtocol() {
        return RetrofitUtils.getProductProtocol();
    }

    @Override
    public Observable getSplashAd(int advertCode, float ratio) {
        return RetrofitUtils.getBaseAppInstance().splash(advertCode, ratio);
    }

    @Override
    public Observable getAdVert(int id) {
        Observable observer = RetrofitUtils.getBaseAppInstance().getAdVert(id);
        return observer;
    }
    @Override
    public Observable getJPushMessage(Context mContext,long lastTime) {
        return RetrofitUtils.getBaseAppInstance().getJPushMessage(mContext,lastTime);
    }
}
