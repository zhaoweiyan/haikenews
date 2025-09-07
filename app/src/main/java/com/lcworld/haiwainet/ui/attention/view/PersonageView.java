package com.lcworld.haiwainet.ui.attention.view;

import com.lcworld.haiwainet.ui.login.bean.UserBean;

import java.util.List;

import mvp.cn.common.MvpView;

/**
 * 作者 Wang
 * 日期 2017/11/15.
 * 描述 个人详情的的view层
 */

public interface PersonageView extends MvpView {
    /**
     * 个人详情
     */
    void setUserInfoData(List<UserBean> data);
}
