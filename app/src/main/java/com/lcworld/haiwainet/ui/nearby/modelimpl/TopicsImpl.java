package com.lcworld.haiwainet.ui.nearby.modelimpl;


import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.nearby.model.TopicsModel;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 附近的新鲜事
 */

public class TopicsImpl implements TopicsModel {
    @Override
    public Observable nearTopicsNew(int current,int days,int type,String currlat,String currlng) {
        Observable observer = RetrofitUtils.getBaseAppInstance().nearTopicsNew(current,days,type,currlat,currlng);
        return observer;
    }

    @Override
    public Observable getTopics(double latitude, double longitude) {
        Observable observer = RetrofitUtils.getBaseAppInstance().getTopics(latitude,longitude);
        return observer;
    }


    @Override
    public Observable nearFreshNews(int currentPage) {
        Observable observer = RetrofitUtils.getBaseAppInstance().nearFreshNews(currentPage);
        return observer;
    }

}
