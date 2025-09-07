package com.lcworld.haiwainet.ui.home.modelimpl;


import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.home.model.FirstTimeModel;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 新闻详情
 */

public class FirstTimeImpl implements FirstTimeModel {


    @Override
    public Observable firstTimeList(String templateCode,int current) {
        Observable observable = RetrofitUtils.getBaseAppInstance().firstTimeList(templateCode,current);
        return observable;
    }
    @Override
    public Observable alertsList(String templateCode, long startSendTime, long endSendTime) {
        Observable observable = RetrofitUtils.getBaseAppInstance().alertsList(templateCode,startSendTime,endSendTime);
        return observable;
    }

    @Override
    public Observable firstTimeFigure(String advertCode) {
        Observable observable = RetrofitUtils.getBaseAppInstance().firstTimeFigure(advertCode);
        return observable;
    }
}
