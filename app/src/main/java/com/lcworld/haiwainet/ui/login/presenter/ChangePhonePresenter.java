package com.lcworld.haiwainet.ui.login.presenter;

import android.view.Gravity;
import android.view.View;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.widget.dialog.CountryPop;
import com.lcworld.haiwainet.ui.login.activity.ChangePhoneActivity;
import com.lcworld.haiwainet.ui.login.bean.VerificationCodeResponse;
import com.lcworld.haiwainet.ui.login.model.ChangePhoneModel;
import com.lcworld.haiwainet.ui.login.model.LoginModel;
import com.lcworld.haiwainet.ui.login.view.ChangePhoneView;
import com.lcworld.haiwainet.ui.login.view.LoginView;
import com.lcworld.haiwainet.ui.mine.bean.AddressResponse;
import com.lcworld.haiwainet.ui.mine.bean.CountryCodeBean;

import mvp.cn.rx.MvpRxPresenter;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */

public class ChangePhonePresenter extends MvpRxPresenter<ChangePhoneModel, ChangePhoneView> {

    public void getCountry() {
        getView().showProgressDialog();
        getModel().getCountry().subscribe(new RxSubscriberCallBack<AddressResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                getView().dismissProgressDialog();
            }

            @Override
            public void onSuccess(AddressResponse addressResponse) {
                getView().dismissProgressDialog();
                if (addressResponse != null && addressResponse.getData() != null)
                    getView().getCountrySucc(addressResponse);
            }
        });
    }


    /**
     * 发送验证码
     */
    public void getCode(final String ticket, final String randstr, final String phoneNo, final String phoneCode, String verifyType) {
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
                if (getView() == null) {
                    return;
                }
                getView().getVerificationCodefail(message);
            }

            @Override
            public void onSuccess(VerificationCodeResponse verificationCodeResponse) {
                if (getView() == null) {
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
                ToastUtil.showShort(StringUtil.setStrText(message));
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
