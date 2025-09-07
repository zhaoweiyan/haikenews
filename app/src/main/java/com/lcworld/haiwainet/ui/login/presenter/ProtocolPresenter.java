package com.lcworld.haiwainet.ui.login.presenter;

import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.ui.login.bean.ProtocolBean;
import com.lcworld.haiwainet.ui.login.bean.VerificationCodeResponse;
import com.lcworld.haiwainet.ui.login.model.ChangePhoneModel;
import com.lcworld.haiwainet.ui.login.model.ProtocolModel;
import com.lcworld.haiwainet.ui.login.view.ChangePhoneView;
import com.lcworld.haiwainet.ui.login.view.ProtocolView;
import com.lcworld.haiwainet.ui.mine.bean.AddressResponse;
import com.lcworld.haiwainet.ui.mine.bean.CountryCodeBean;

import mvp.cn.rx.MvpRxPresenter;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */

public class ProtocolPresenter extends MvpRxPresenter<ProtocolModel, ProtocolView> {

    public void getProtocol() {
        getView().showProgressDialog();
        getModel().getProtocol().subscribe(new RxSubscriberCallBack<BaseDataResponse<ProtocolBean>>(getView()) {

            @Override
            public void onFailed(String message) {
                getView().dismissProgressDialog();
            }

            @Override
            public void onSuccess(BaseDataResponse<ProtocolBean> protocolBeanBaseDataResponse) {
                getView().dismissProgressDialog();
                if (protocolBeanBaseDataResponse != null && protocolBeanBaseDataResponse.getData() != null){
                    ProtocolBean protocolBean = protocolBeanBaseDataResponse.getData();
                    getView().getProtocolSucc(protocolBean);
                }

            }
        });
    }
}
