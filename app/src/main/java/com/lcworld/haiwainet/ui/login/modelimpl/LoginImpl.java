package com.lcworld.haiwainet.ui.login.modelimpl;


import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.login.model.LoginModel;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 读报
 */

public class LoginImpl implements LoginModel {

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
    public Observable thirdpartlogin(String type, String thirdCode, String weiboToken) {
        Observable observer = RetrofitUtils.getBaseAppInstance().thirdpartlogin2(type,thirdCode,weiboToken);
        return observer;
    }

    @Override
    public Observable getCode(String ticket, String randstr,String phoneNo, String phoneCode,String verifyType) {
        Observable observer = RetrofitUtils.getBaseAppInstance().getVerificationCode(ticket,randstr,phoneNo, phoneCode,verifyType);
        return observer;
    }

    //中国+86
    @Override
    public Observable getCountryCode(Double Lat, Double lon) {
        Observable observable = RetrofitUtils.getBaseAppInstance().getCountryCode( Lat,  lon);
        return observable;
    }

}
