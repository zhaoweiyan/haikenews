package com.lcworld.haiwainet.ui.login.view;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.login.bean.UserBean;

import java.util.List;

import mvp.cn.common.MvpView;


/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface RegisterView extends MvpView {
    public void loginSucc(LoginBean bean);
    /**
     * 注册成功
     */
    public void registSucc(LoginBean bean);

    /**
     * 注册失败
     */
    public void registError(String message);


    public void getUserInfoSucc(List<UserBean> mList);

    public void loginError(String msg);


    /**
     * 验证码发送成功
     */
    public void getVerificationCodesucc();

    /**
     * 验证码发送失败
     */
    public void getVerificationCodefail(String message);


    /**
     * 密码重置成功
     */
    public void resetpasswordsucc(BaseResponse mResponse);

    /**
     * 密码重置失败
     */
    public void resetpasswordfail();

    public void bindPhoneSucc(LoginBean loginBean);
}
