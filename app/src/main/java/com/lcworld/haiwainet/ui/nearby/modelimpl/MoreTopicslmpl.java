package com.lcworld.haiwainet.ui.nearby.modelimpl;

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.nearby.model.MoreTopicsModel;

import rx.Observable;

/**
 * Created by 李振强 on 2018/7/30.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public class MoreTopicslmpl implements MoreTopicsModel {
    @Override
    public Observable nearByNews(double longtitude,double latitude,String topLeftLon, String topLeftLat, String bottomRightLon,String bottomRightLat,int currentPage,int dayTime,String memberid) {
        Observable observer = RetrofitUtils.getBaseAppInstance().nearByNews(longtitude,latitude,topLeftLon,topLeftLat,bottomRightLon,bottomRightLat,currentPage,dayTime,memberid);
        return observer;
    }
}
