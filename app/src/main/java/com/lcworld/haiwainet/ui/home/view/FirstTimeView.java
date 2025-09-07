package com.lcworld.haiwainet.ui.home.view;


import com.lcworld.haiwainet.ui.home.bean.FirstTimeBean;
import com.lcworld.haiwainet.ui.home.bean.FirstTimeFigureBean;

import mvp.cn.common.MvpView;

public interface FirstTimeView extends MvpView {


    void setFirstTimeListData(FirstTimeBean firstTimeBean);
    void setFirstTimeFailed();

    void setFirstTimeFigureData(FirstTimeFigureBean firstTimeFigureData);
}
