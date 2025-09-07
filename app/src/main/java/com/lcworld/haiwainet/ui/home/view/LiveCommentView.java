package com.lcworld.haiwainet.ui.home.view;


import com.lcworld.haiwainet.ui.home.bean.LiveMessageBean;

import java.util.List;

import mvp.cn.common.MvpView;

public interface LiveCommentView extends MvpView {

    void setHistoryData(List<LiveMessageBean> lists);
    void setHistoryFail();

    void sendMessageSuccess(LiveMessageBean data);
}
