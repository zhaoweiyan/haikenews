package com.lcworld.haiwainet.ui.nearby.view;

import com.lcworld.haiwainet.cache.bean.NewsBean;

import java.util.List;

import mvp.cn.common.MvpView;

/**
 * Created by 李振强 on 2018/7/30.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public interface MoreTopicsView extends MvpView {
    public void setData(List<NewsBean> list);

    public void stopRefresh();
}
