package com.lcworld.haiwainet.ui.login.modelimpl;


import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.login.model.ChangePhoneModel;
import com.lcworld.haiwainet.ui.login.model.LoginModel;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 读报
 */

public class ChangePhoneImpl implements ChangePhoneModel {

    @Override
    public Observable getCountry() {
        Observable observer = RetrofitUtils.getBaseAppInstance().getCountry();
        return observer;
    }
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
    public Observable changePhone(String beforePhone, String changePhone,String countryCode, String smsCode) {
        Observable observer = RetrofitUtils.getBaseAppInstance().changePhone( beforePhone,  changePhone, countryCode,  smsCode);
        return observer;
    }

    //中国+86
    @Override
    public Observable getCountryCode(Double Lat, Double lon) {
        Observable observable = RetrofitUtils.getBaseAppInstance().getCountryCode( Lat,  lon);
        return observable;
    }
}
