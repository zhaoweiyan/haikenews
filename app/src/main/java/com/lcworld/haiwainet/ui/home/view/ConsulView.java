package com.lcworld.haiwainet.ui.home.view;


import com.lcworld.haiwainet.ui.home.bean.ChildChannelBean;
import com.lcworld.haiwainet.ui.home.bean.SecurityReminderBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;

import java.util.List;

import mvp.cn.common.MvpView;

public interface ConsulView extends MvpView {

    void setChannelData(List<ChildChannelBean> data);
    void setSecurityReminderData(List<SecurityReminderBean.DataBean> data);
    void setData(List<BaseSearchBean> list);
    void stopRefresh();
}
