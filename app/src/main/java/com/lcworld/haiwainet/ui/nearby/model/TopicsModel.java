package com.lcworld.haiwainet.ui.nearby.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 附近的新鲜事
 */
public interface TopicsModel extends MvpModel {

    /**
     * create by lugq
     */
    Observable nearTopicsNew(int current,int refreshOrLoadMore,int type,String currlat,String currlng);


    Observable getTopics(double latitude, double longitude);


    Observable nearFreshNews(int currentPage);
}
