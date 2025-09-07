package com.lcworld.haiwainet.ui.login.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface ChangePhoneModel extends MvpModel {

    Observable getCountry();
    Observable getCode(String ticket,String randstr,String phoneNo,String phoneCode,String verifyType);
    Observable testCode(String  phoneNo,String verCode, String countryCode, String phoneType);
    Observable changePhone(String beforePhone, String changePhone,String countryCode, String smsCode);
    Observable getCountryCode(Double Lat, Double lon);//中国+86
}
