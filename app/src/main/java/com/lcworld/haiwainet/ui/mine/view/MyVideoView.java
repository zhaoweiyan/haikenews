package com.lcworld.haiwainet.ui.mine.view;

import com.lcworld.haiwainet.ui.home.bean.SmallVideoListBean;

import mvp.cn.common.MvpView;

public interface MyVideoView extends MvpView {
    void setData(SmallVideoListBean data);

    void deleteSuccess();

    void stopRefresh();
}
