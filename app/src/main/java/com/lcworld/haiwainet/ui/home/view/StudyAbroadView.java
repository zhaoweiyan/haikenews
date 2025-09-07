package com.lcworld.haiwainet.ui.home.view;

import com.lcworld.haiwainet.ui.home.bean.ChildChannelBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdContentBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

import mvp.cn.common.MvpView;

public interface StudyAbroadView extends MvpView {
    void setData(List<BaseSearchBean> list);

    void stopRefresh();

    void setAdData(AdContentBean data);

    void setChildChannel(List<ChildChannelBean> data);

    void setMoocsData(List<BaseSearchBean> list);
}
