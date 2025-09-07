package com.lcworld.haiwainet.ui.mine.view;

import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.login.bean.UserBean;

import java.util.List;

import mvp.cn.common.MvpView;

/**
 * Created by Lenovo on 2017/11/20.
 */

public interface PGCLoginView extends MvpView {

    public void getPgcLogin(LoginBean loginBean);

    public void getPgcUserInfo(List<UserBean> mList);
    public void getPgcLoginError(String message);
}
