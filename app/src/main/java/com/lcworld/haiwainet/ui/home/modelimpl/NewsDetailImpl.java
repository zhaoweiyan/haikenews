package com.lcworld.haiwainet.ui.home.modelimpl;


import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.home.model.NewsDetailModel;
import com.lcworld.haiwainet.ui.home.model.NewsDetailsModel;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 新闻详情
 */

public class NewsDetailImpl implements NewsDetailModel {

    @Override
    public Observable recommendVideoList(int current, int size, String contentCode, String contentType) {
        Observable observable = RetrofitUtils.getBaseAppInstance().recommendVideoList(current, size, contentCode, contentType);
        return observable;
    }
}
