package com.lcworld.haiwainet.ui.login.presenter;

import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.login.model.VerifyPhoneModel;
import com.lcworld.haiwainet.ui.login.view.VerifyPhoneView;
import com.lcworld.haiwainet.ui.mine.bean.CountryCodeBean;

import java.util.List;

import mvp.cn.rx.MvpRxPresenter;

/**
 * Created by yangxeu on 18/1/12.
 */

public class VerifyPhonePresenter extends MvpRxPresenter<VerifyPhoneModel, VerifyPhoneView> {

    /**
     * 微信绑定
     * 权宜之计，这里暂时不用这个方法，不能删除
     */
    public void bindThirdLogin(String loginType,String openId, String unionId, String mediaName, String icon, String phone,String countryCode,String smsCode,String password) {
        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog();
        getModel().bindThirdLogin( loginType,openId, unionId, mediaName, icon, phone, countryCode, smsCode, password).subscribe(new RxSubscriberCallBack<BaseDataResponse<LoginBean>>(getView()) {


            @Override
            public void onFailed(String message) {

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



    public void getCountryCode(Double Lat, Double lon) {
        getView().showProgressDialog();
        getModel().getCountryCode( Lat,  lon).subscribe(new RxSubscriberCallBack<BaseDataResponse<CountryCodeBean>>(getView()) {

            @Override
            public void onFailed(String message) {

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
