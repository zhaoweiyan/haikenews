package com.lcworld.haiwainet.ui.login.modelimpl;


import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.login.model.InputVerificationModel;
import com.lcworld.haiwainet.ui.login.model.LoginModel;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 读报
 */

public class InputVerificationCodeImpl implements InputVerificationModel {

    @Override
    public Observable getCode(String ticket, String randstr,String phoneNo, String phoneCode,String verifyType) {
        Observable observer = RetrofitUtils.getBaseAppInstance().getVerificationCode(ticket,randstr,phoneNo, phoneCode,verifyType);
        return observer;
    }
    @Override
    public Observable testCode(String phoneNo, String verCode, String countryCode, String phoneType) {
        Observable observer = RetrofitUtils.getBaseAppInstance().testCode( phoneNo,  verCode,   countryCode, phoneType);
        return observer;
    }
    @Override
    public Observable login(String memberName, String password, String countryId,String loginType) {
        Observable observer = RetrofitUtils.getBaseAppInstance().login(memberName, password, countryId,loginType);
        return observer;
    }
    @Override
    public Observable getUserInfo(String media_id) {
        Observable observer = RetrofitUtils.getBaseAppInstance().searchMediainfo("ugc",media_id);
        return observer;
    }

    @Override
    public Observable changePhone(String beforePhone, String changePhone, String countryCode, String smsCode) {
        Observable observer = RetrofitUtils.getBaseAppInstance().changePhone( beforePhone,  changePhone, countryCode,  smsCode);
        return observer;
    }

    @Override
    public Observable bindThirdLogin(String loginType, String openId, String unionId, String mediaName, String icon, String phone, String phoneCode, String smsCode, String password) {
        Observable observer = RetrofitUtils.getBaseAppInstance().bindThirdLogin(  loginType,openId,  unionId,  mediaName, icon, phone, phoneCode, smsCode, password);
        return observer;
    }
    @Override
    public Observable withdraw(String phone, String smsCode) {
        Observable observer = RetrofitUtils.getBaseAppInstance().withdraw(phone, smsCode);
        return observer;
    }
}
