package com.lcworld.haiwainet.ui.login.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface LoginModel extends MvpModel {

    Observable login(String memberName, String password, String countryId,String loginType);

    Observable getUserInfo(String media_id);

    Observable thirdpartlogin(String loginType , String thirdCode, String weiboToken);


    Observable getCode(String ticket,String randstr,String phoneNo,String phoneCode,String verifyType);

    Observable getCountryCode(Double Lat, Double lon);//中国+86
}
