package com.lcworld.haiwainet.ui.login.view;

import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.mine.bean.CountryCodeBean;

import java.util.List;

import mvp.cn.common.MvpView;


/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface LoginView extends MvpView {

    public void loginSucc(LoginBean bean);
    public void getUserInfoSucc(List<UserBean> mList);
    public void loginError(String msg);

    public void thirdpartloginSucc(LoginBean bean);

    public void thirdpartloginFail();

    public void unRegistError();

    /**
     * 验证码发送成功
     */
    public void getVerificationCodesucc();

    /**
     * 验证码发送失败
     */
    public void getVerificationCodefail(String message);

    public void getCountryCode(CountryCodeBean countryCodeBean );
}
