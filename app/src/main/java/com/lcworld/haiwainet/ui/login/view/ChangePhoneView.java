package com.lcworld.haiwainet.ui.login.view;

import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.mine.bean.AddressResponse;
import com.lcworld.haiwainet.ui.mine.bean.CountryCodeBean;

import java.util.List;

import mvp.cn.common.MvpView;


/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface ChangePhoneView extends MvpView {

    void getCountrySucc(AddressResponse addressResponse);

    /**
     * 验证码发送成功
     */
    public void getVerificationCodesucc();

    /**
     * 验证码发送失败
     */
    public void getVerificationCodefail(String message);

    /**
     * 验证码正确
     */
    public void testCodesucc();

    /**
     * 验证码错误
     */
    public void testCodefail(String message);

    /**
     * 修改成功
     */
    public void changePhonesucc();

    public void getCountryCode(CountryCodeBean countryCodeBean );
}
