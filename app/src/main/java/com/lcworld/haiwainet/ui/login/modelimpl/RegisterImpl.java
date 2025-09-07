package com.lcworld.haiwainet.ui.login.modelimpl;


import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.login.model.RegisterModel;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 读报
 */

public class RegisterImpl implements RegisterModel {

    @Override
    public Observable login(String memberName, String password, String countryId,String loginType) {
        Observable observer = RetrofitUtils.getBaseAppInstance().login(memberName, password, countryId,loginType);
        return observer;
    }

    @Override
    public Observable register(String mobile, String pwd, String country_code,String verify_code) {
        Observable observer = RetrofitUtils.getBaseAppInstance().register(mobile, pwd, country_code, verify_code);
        return observer;
    }

    @Override
    public Observable getUserInfo(String media_id) {
        Observable observer = RetrofitUtils.getBaseAppInstance().searchMediainfo("ugc",media_id);
        return observer;
    }

    @Override
    public Observable getCode(String ticket, String randstr,String phoneNo, String phoneCode,String verifyType) {
        Observable observer = RetrofitUtils.getBaseAppInstance().getVerificationCode(ticket,randstr,phoneNo, phoneCode,verifyType);
        return observer;
    }


    @Override
    public Observable resetPassword(String phoneNo,  String newPwd, String confirmPwd,String code) {
        Observable observer = RetrofitUtils.getBaseAppInstance().resetPassword(phoneNo, newPwd, confirmPwd,code);
        return observer;
    }

    @Override
    public Observable bindThirdLogin(String loginType,String openId, String unionId, String mediaName,String icon,String phone,String phoneCode,String smsCode,String password) {
        Observable observer = RetrofitUtils.getBaseAppInstance().bindThirdLogin(  loginType,openId,  unionId,  mediaName, icon, phone, phoneCode, smsCode, password);
        return observer;
    }
}
