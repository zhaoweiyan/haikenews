package com.lcworld.haiwainet.ui.login.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface RegisterModel extends MvpModel {

    Observable  register(String mobile, String pwd, String country_code,String verify_code);
    Observable login(String memberName, String password, String countryId,String loginType);
    Observable getUserInfo(String media_id);


    Observable getCode(String ticket,String randstr,String phoneNo,String phoneCode,String verifyType);

    Observable resetPassword(String phoneNo,  String newPwd, String confirmPwd,String cod);

    Observable bindThirdLogin(String loginType,String openId, String unionId, String mediaName,String icon,String phone,String phoneCode,String smsCode,String password);
}
