package com.lcworld.haiwainet.ui.home.view;


import com.lcworld.haiwainet.cache.bean.NewsBean;

import java.util.List;

import mvp.cn.common.MvpView;


/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface SpecialNewsView extends MvpView {

    public void setData(List<NewsBean> list);

    public void stopRefresh();
}
