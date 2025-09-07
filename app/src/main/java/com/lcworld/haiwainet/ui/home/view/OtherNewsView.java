package com.lcworld.haiwainet.ui.home.view;


import com.lcworld.haiwainet.ali.AdvertOutBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

import mvp.cn.common.DoClickRefreshMvpView;


/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface OtherNewsView extends DoClickRefreshMvpView {

    public void setData(List<BaseSearchBean> list);

    public void setAdvertOut(AdvertOutBean advertOutBean);


    public void stopRefresh();
}
