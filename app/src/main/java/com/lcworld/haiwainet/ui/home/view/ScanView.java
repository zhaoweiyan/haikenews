package com.lcworld.haiwainet.ui.home.view;

import com.lcworld.haiwainet.ui.home.bean.ScanLoginBean;

import mvp.cn.common.MvpView;

public interface ScanView extends MvpView {

    void getMediaMemberSuccess(ScanLoginBean scanLoginBean);
    void getMediaMemberFail();

}
