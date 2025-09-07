package com.lcworld.haiwainet.ui.login.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface InputVerificationModel extends MvpModel {
    Observable getCode(String ticket,String randstr,String phoneNo,String phoneCode,String verifyType);
    Observable testCode(String  phoneNo,String verCode, String countryCode, String phoneType);
    Observable login(String memberName, String password, String countryId,String loginType);
    Observable getUserInfo(String media_id);
    Observable changePhone(String beforePhone, String changePhone,String countryCode, String smsCode);
    Observable bindThirdLogin(String loginType,String openId, String unionId, String mediaName,String icon,String phone,String phoneCode,String smsCode,String password);
    Observable withdraw(String phone,String smsCode);
}
