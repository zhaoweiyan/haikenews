package com.lcworld.haiwainet.ui.login.modelimpl;

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.login.model.VerifyPhoneModel;

import rx.Observable;

/**
 * Created by yangxeu on 18/1/12.
 */

public class VerifyPhoneImpl implements VerifyPhoneModel {

    @Override
    public Observable bindThirdLogin(String loginType,String openId, String unionId, String mediaName,String icon,String phone,String countryCode,String smsCode,String password) {
        Observable observer = RetrofitUtils.getBaseAppInstance().bindThirdLogin(  loginType,openId,  unionId,  mediaName, icon, phone, countryCode,smsCode, password);
        return observer;
    }

    @Override
    public Observable getUserInfo(String media_id) {
        Observable observer = RetrofitUtils.getBaseAppInstance().searchMediainfo("ugc",media_id);
        return observer;
    }

    //中国+86
    @Override
    public Observable getCountryCode(Double Lat, Double lon) {
        Observable observable = RetrofitUtils.getBaseAppInstance().getCountryCode( Lat,  lon);
        return observable;
    }
}
