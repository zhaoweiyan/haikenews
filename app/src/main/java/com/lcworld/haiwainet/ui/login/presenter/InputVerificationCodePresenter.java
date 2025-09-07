package com.lcworld.haiwainet.ui.login.presenter;

import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.login.bean.VerificationCodeResponse;
import com.lcworld.haiwainet.ui.login.model.InputVerificationModel;
import com.lcworld.haiwainet.ui.login.model.LoginModel;
import com.lcworld.haiwainet.ui.login.view.InputVerificationCodeView;
import com.lcworld.haiwainet.ui.login.view.LoginView;
import com.lcworld.haiwainet.ui.mine.bean.CountryCodeBean;

import java.util.List;

import mvp.cn.rx.MvpRxPresenter;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */

public class InputVerificationCodePresenter extends MvpRxPresenter<InputVerificationModel, InputVerificationCodeView> {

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
     * 验证验证码是否正确
     */
    public void testCode(String phoneNumber, String verCode,  String countryCode, String phoneType) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog();
        getModel().testCode(phoneNumber, verCode,  countryCode,  phoneType).subscribe(new RxSubscriberCallBack<BaseResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
                getView().testCodefail(message);
            }

            @Override
            public void onSuccess(BaseResponse baseResponse) {
                if (getView() == null) {
                    return;
                }
                //发送成功
                getView().testCodesucc();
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
                getView().dismissProgressDialog();
                getView().loginSucc(mResponse.getData());
            }

        });
    }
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
     * 修改手机号
     */
    public void changePhone(String beforePhone, String changePhone, String countryCode, String smsCode) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog();
        getModel().changePhone(beforePhone, changePhone,  countryCode, smsCode).subscribe(new RxSubscriberCallBack<BaseResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
                getView().changePhoneError(message);
            }

            @Override
            public void onSuccess(BaseResponse baseResponse) {
                if (getView() == null) {
                    return;
                }
                //修改成功
                getView().changePhonesucc();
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
    /**
     * 账号注销
     */
    public void withdraw(String phone,String smsCode) {
        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog();
        getModel().withdraw( phone,smsCode).subscribe(new RxSubscriberCallBack<BaseResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if(getView()==null){
                    return;
                }
                getView().dismissProgressDialog();
                getView().withDrawFail(message);
            }

            @Override
            public void onSuccess(BaseResponse userResponse) {
                if(getView()==null){
                    return;
                }
                getView().withDrawSucc();
            }
        });
    }

}
