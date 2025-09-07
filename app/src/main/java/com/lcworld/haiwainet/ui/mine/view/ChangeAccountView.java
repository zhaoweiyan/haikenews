package com.lcworld.haiwainet.ui.mine.view;

import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.login.bean.TokenBean;
import com.lcworld.haiwainet.ui.login.bean.UserBean;

import java.util.List;

import mvp.cn.common.MvpView;

/**
 * Created by Lenovo on 2017/11/20.
 */

public interface ChangeAccountView extends MvpView {

    public void getPgcSucc(List<LoginBean> mList);

    public void setUserData(List<UserBean> list);
    public void setNewToken(TokenBean token,LoginBean loginBean);
    public void setNewTokenFial(String message);
}
