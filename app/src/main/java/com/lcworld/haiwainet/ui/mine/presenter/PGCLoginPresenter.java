package com.lcworld.haiwainet.ui.mine.presenter;

import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.mine.model.PGCLoginModel;
import com.lcworld.haiwainet.ui.mine.view.PGCLoginView;

import java.util.List;

import mvp.cn.rx.MvpRxPresenter;

/**
 * Created by Lenovo on 2017/11/20.
 */

public class PGCLoginPresenter extends MvpRxPresenter<PGCLoginModel, PGCLoginView> {

    /**
     *
     */
    public void getPgcLogin(String email, String password,String pgcId) {
        getView().showProgressDialog();
        getModel().getPgcLogin(email, password,pgcId).subscribe(new RxSubscriberCallBack<BaseDataResponse<LoginBean>>(getView()) {

            @Override
            public void onFailed(String message) {
                if(getView()==null){
                    return;
                }
                getView().dismissProgressDialog();
                getView().getPgcLoginError(message);
            }

            @Override
            public void onSuccess(BaseDataResponse<LoginBean> listBaseDataResponse) {
                if(getView()==null){
                    return;
                }
                getView().dismissProgressDialog();
                getView().getPgcLogin(listBaseDataResponse.getData());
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
                getView().getPgcUserInfo(userResponse.getData());
            }
        });
    }
}
