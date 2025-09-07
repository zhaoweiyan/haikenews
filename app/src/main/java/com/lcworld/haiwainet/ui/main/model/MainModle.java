package com.lcworld.haiwainet.ui.main.model;

import android.content.Context;

import com.google.android.exoplayer2.C;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * Created by JokerWan on 2018/6/5.
 * WeChat: wjc398556712
 * Function:
 */

public interface MainModle extends MvpModel{
    Observable visitorLogin(Context mContext);
    Observable getProductProtocol();

    Observable getSplashAd(int advertCode, float ratio);
    Observable getAdVert(int id);
    Observable getJPushMessage(Context mContext, long lastTime);
}
