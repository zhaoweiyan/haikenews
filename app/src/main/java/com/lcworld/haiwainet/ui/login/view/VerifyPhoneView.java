package com.lcworld.haiwainet.ui.login.view;


import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.mine.bean.CountryCodeBean;

import java.util.List;

import mvp.cn.common.MvpView;

/**
 * Created by yangxeu on 18/1/12.
 */

public interface VerifyPhoneView extends MvpView {
    public void bindPhoneSucc(LoginBean loginBean);
    public void getUserInfoSucc(List<UserBean> mList);

    public void getCountryCode(CountryCodeBean countryCodeBean );
}
