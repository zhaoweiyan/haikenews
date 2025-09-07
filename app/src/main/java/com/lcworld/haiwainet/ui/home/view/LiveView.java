package com.lcworld.haiwainet.ui.home.view;

import com.lcworld.haiwainet.ui.home.bean.AppointmentBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdContentBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.response.AttentionBean;

import java.util.List;

import mvp.cn.common.DoClickRefreshMvpView;

public interface LiveView extends DoClickRefreshMvpView {


    public void setData(List<BaseSearchBean> list, boolean onlyUpdate);

    void appointmentSuccess(AppointmentBean.DataBean data);

    void followSuccess(AttentionBean data);

    void upLiveSuccess(String relatedId, int type);

    void setAdData(AdContentBean data);
    void setAdDataFail();
    public void stopRefresh();
}
