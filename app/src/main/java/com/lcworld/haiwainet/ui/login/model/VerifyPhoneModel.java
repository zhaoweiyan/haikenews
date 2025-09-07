package com.lcworld.haiwainet.ui.login.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * Created by yangxeu on 18/1/12.
 */

public interface VerifyPhoneModel extends MvpModel {

    Observable bindThirdLogin(String loginType,String openId, String unionId, String mediaName,String icon,String phone,String countryCode,String smsCode,String password);
    Observable getUserInfo(String media_id);
    Observable getCountryCode(Double Lat, Double lon);//中国+86
}
