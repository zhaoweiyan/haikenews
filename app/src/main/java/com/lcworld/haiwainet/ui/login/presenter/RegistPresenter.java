package com.lcworld.haiwainet.ui.login.presenter;

import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.login.bean.VerificationCodeResponse;
import com.lcworld.haiwainet.ui.login.model.RegisterModel;
import com.lcworld.haiwainet.ui.login.view.RegisterView;

import java.util.List;

import mvp.cn.rx.MvpRxPresenter;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 注册
 */

public class RegistPresenter extends MvpRxPresenter<RegisterModel, RegisterView> {
    /**
     * 注册
     */
    public void register(String mobile, String pwd, String country_code, String verify_code) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog();
        getModel().register(mobile, pwd, country_code, verify_code).subscribe(new RxSubscriberCallBack<BaseDataResponse<LoginBean>>(getView()) {

            @Override
            public void onFailed(String message) {
                if(getView()==null){
                    return;
                }
                getView().registError(message);
            }

            @Override
            public void onSuccess(BaseDataResponse<LoginBean> mResponse) {
                if(getView()==null){
                    return;
                }
                getView().registSucc(mResponse.getData());
            }
        });
    }

    /**
     * 用户名密码登录
     */
    public void login(final String memberName, final String password, String countryId,String loginType) {
        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog();
        getModel().login(memberName, password, countryId,loginType).subscribe(new RxSubscriberCallBack<BaseDataResponse<LoginBean>>(getView()) {

            @Override
            public void onFailed(String message) {
                if(getView()==null){
                    return;
                }
                getView().dismissProgressDialog();
                getView().loginError(message);
            }

            @Override
            public void onSuccess(BaseDataResponse<LoginBean> mResponse) {
                if(getView()==null){
                    return;
                }
                getView().loginSucc(mResponse.getData());
            }

        });
    }

    /**
     * 登陆或注册成功后获取用户信息
     */
    /**
     * 登陆或注册成功后获取用户信息
     */
    public void getUserInfo(String media_id) {
        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog();
        getModel().getUserInfo(media_id).subscribe(new RxSubscriberCallBack<BaseDataResponse<List<UserBean>>>(getView()) {


            @Override
            public void onFailed(String message) {
                if(getView()==null){
                    return;
                }
                getView().dismissProgressDialog();
                getView().loginError(message);
            }

            @Override
            public void onSuccess(BaseDataResponse<List<UserBean>> userResponse) {
                if(getView()==null){
                    return;
                }
                getView().getUserInfoSucc(userResponse.getData());
            }
        });
    }
    /**
     * 发送验证码
     */
    public void getCode(final String ticket, final String randstr, final String phoneNo, final String phoneCode,String verifyType) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog();
        getModel().getCode(ticket, randstr, phoneNo, phoneCode, verifyType).subscribe(new RxSubscriberCallBack<VerificationCodeResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if(getView()==null){
                    return;
                }
                getView().getVerificationCodefail(message);
            }

            @Override
            public void onSuccess(VerificationCodeResponse verificationCodeResponse) {
                if(getView()==null){
                    return;
                }
                //发送成功
                getView().getVerificationCodesucc();
            }
        });
    }

    /**
     * 重置密码
     */
    public void resetpassword(String phoneNo,  String newPwd, String confirmPwd,String cod) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog();
        getModel().resetPassword( phoneNo,   newPwd,  confirmPwd, cod).subscribe(new RxSubscriberCallBack<BaseResponse>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseResponse mResponse) {
                if(getView()==null){
                    return;
                }
                getView().resetpasswordsucc(mResponse);
            }
        });
    }

    /**
     * 微信绑定
     */
    public void bindThirdLogin(String loginType,String openId, String unionId, String mediaName, String icon, String phone,String phoneCode,String smsCode,String password) {
        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog();
        getModel().bindThirdLogin( loginType,openId, unionId, mediaName, icon, phone, phoneCode,smsCode, password).subscribe(new RxSubscriberCallBack<BaseDataResponse<LoginBean>>(getView()) {


            @Override
            public void onFailed(String message) {
                if(getView()==null){
                    return;
                }
                getView().dismissProgressDialog();
                getView().loginError(message);
            }

            @Override
            public void onSuccess(BaseDataResponse<LoginBean> userResponse) {
                if(getView()==null){
                    return;
                }
                getView().bindPhoneSucc(userResponse.getData());
            }
        });
    }

}
