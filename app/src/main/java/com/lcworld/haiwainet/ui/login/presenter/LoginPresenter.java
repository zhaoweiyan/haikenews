package com.lcworld.haiwainet.ui.login.presenter;

import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.login.bean.VerificationCodeResponse;
import com.lcworld.haiwainet.ui.login.model.LoginModel;
import com.lcworld.haiwainet.ui.login.view.LoginView;
import com.lcworld.haiwainet.ui.mine.bean.CountryCodeBean;

import java.util.List;

import mvp.cn.rx.MvpRxPresenter;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */

public class LoginPresenter extends MvpRxPresenter<LoginModel, LoginView> {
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
     * 三方登陆验证
     */
    public void thirdpartlogin(String loginType, String userId, String weiboToken) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog();
        getModel().thirdpartlogin(loginType, userId, weiboToken).subscribe(new RxSubscriberCallBack<BaseDataResponse<LoginBean>>(getView()) {

            @Override
            public void onFailed(String message) {
                if(getView()==null){
                    return;
                }
                getView().loginError(message);
            }

            @Override
            public void onSuccess(BaseDataResponse<LoginBean> userResponse) {
                if(getView()==null){
                    return;
                }
                //第三方没做呢接口 10.16
                getView().thirdpartloginSucc(userResponse.getData());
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


    public void getCountryCode(Double Lat, Double lon) {
        getModel().getCountryCode( Lat,  lon).subscribe(new RxSubscriberCallBack<BaseDataResponse<CountryCodeBean>>(getView()) {

            @Override
            public void onFailed(String message) {
                ToastUtil.showShort(StringUtil.setStrText(message));
            }

            @Override
            public void onSuccess(BaseDataResponse<CountryCodeBean> mResponse) {
                if(getView()==null){
                    return;
                }
                getView().getCountryCode(mResponse.getData());
            }

        });
    }
}
