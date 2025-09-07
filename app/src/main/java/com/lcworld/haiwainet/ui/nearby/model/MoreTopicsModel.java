package com.lcworld.haiwainet.ui.nearby.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * Created by 李振强 on 2018/7/30.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public interface MoreTopicsModel extends MvpModel {
    Observable nearByNews(double longtitude,double latitude,String topLeftLon, String topLeftLat, String bottomRightLon,String bottomRightLat,int currentPage,int dayTime,String memberid);
}
