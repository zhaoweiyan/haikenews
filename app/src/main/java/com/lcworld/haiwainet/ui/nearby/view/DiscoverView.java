package com.lcworld.haiwainet.ui.nearby.view;


import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.home.bean.ChildChannelBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdContentBean;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;

import java.util.List;

import mvp.cn.common.MvpView;

public interface DiscoverView extends MvpView {

    void setDetailsData(BaseSearchResponse baseSearchResponse);
    void stopRefresh();
}
