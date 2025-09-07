package com.lcworld.haiwainet.ui.nearby.view;


import com.lcworld.haiwainet.ui.main.bean.SearchHuatiResponse;
import com.lcworld.haiwainet.ui.nearby.bean.TopicsBean;

import java.util.List;

import mvp.cn.common.MvpView;


/**
 * 日期 2018/11/22.
 * 描述
 */
public interface TopicsView extends MvpView {

    void setData(List<TopicsBean> list,  int refreshOrLoadMore);
    void setData(List<TopicsBean> list);

    void stopRefresh();

    void setTopicsData(SearchHuatiResponse mResponse);

}
