package com.lcworld.haiwainet.ui.circle.view;

import com.lcworld.haiwainet.ui.circle.bean.AttentionCircleBean;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;

import mvp.cn.common.MvpView;


/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface CircleDetailView extends MvpView {

    public void getCircleDetailSucc(CircleBean circleBean);
    public void attentionCircleSucc(AttentionCircleBean attentionCircleBean);
}
