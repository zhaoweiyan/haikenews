package com.lcworld.haiwainet.ui.nearby.modelimpl;


import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.nearby.model.NewsEventModel;

import rx.Observable;

/**
 * 事件聚合
 */

public class NewsEventImpl implements NewsEventModel {

    @Override
    public Observable eventContents(String memberId, double topLeftLon, double topLeftLat, double bottomRightLon, double bottomRightLat, int days) {
        Observable observable = RetrofitUtils.getBaseAppInstance().eventContents(memberId, topLeftLon, topLeftLat, bottomRightLon, bottomRightLat, days);
        return observable;
    }

    @Override
    public Observable trajectoryContents(String memberid,long eventId, int topicRequired, Integer pageNo, Integer pageSize,double longtitude,double latitude ) {
        return RetrofitUtils.getBaseAppInstance().trajectoryContents(memberid,eventId, topicRequired, pageNo, pageSize,longtitude,latitude);
    }

    @Override
    public Observable eventFollow(String memberId, long eventId, int isCollecting) {
        return RetrofitUtils.getBaseAppInstance().eventFollow(memberId, eventId, isCollecting);
    }
}
