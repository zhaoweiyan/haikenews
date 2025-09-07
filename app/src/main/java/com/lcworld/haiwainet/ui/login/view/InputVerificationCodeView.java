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
public interface InputVerificationCodeView extends MvpView {

    /**
     * 验证码发送成功
     */
    void getVerificationCodesucc();

    /**
     * 验证码发送失败
     */
    void getVerificationCodefail(String message);

    /**
     * 验证码正确
     */
    void testCodesucc();

    /**
     * 验证码错误
     */
    void testCodefail(String message);

    void loginSucc(LoginBean bean);

    void loginError(String msg);

    void getUserInfoSucc(List<UserBean> mList);

    void changePhonesucc();

    void changePhoneError(String msg);

    void bindPhoneSucc(LoginBean loginBean);

    void withDrawSucc();
    void withDrawFail(String meg);

}
