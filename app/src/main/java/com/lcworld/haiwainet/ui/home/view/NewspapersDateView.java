package com.lcworld.haiwainet.ui.home.view;


import com.lcworld.haiwainet.ui.home.bean.newspapers.TitleBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.LayoutBean;

import java.util.List;

import mvp.cn.common.MvpView;


/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface NewspapersDateView extends MvpView {

    public void setTitleData(List<TitleBean> list);
    public void setLayoutData(List<LayoutBean> list);
}
