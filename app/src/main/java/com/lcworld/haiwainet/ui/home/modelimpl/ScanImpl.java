package com.lcworld.haiwainet.ui.home.modelimpl;


import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.home.model.ScanModel;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 新闻详情
 */

public class ScanImpl implements ScanModel {


    @Override
    public Observable getMediaMember(long pgcId) {
        Observable observable = RetrofitUtils.getBaseAppInstance().getMediaMember(pgcId);
        return observable;
    }
}
