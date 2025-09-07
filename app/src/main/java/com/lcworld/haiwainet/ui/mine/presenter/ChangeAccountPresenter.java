package com.lcworld.haiwainet.ui.mine.presenter;

import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.login.bean.TokenBean;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.mine.model.ChangeAccountModel;
import com.lcworld.haiwainet.ui.mine.view.ChangeAccountView;

import java.util.List;

import mvp.cn.rx.MvpRxPresenter;

/**
 * Created by Lenovo on 2017/11/20.
 */

public class ChangeAccountPresenter extends MvpRxPresenter<ChangeAccountModel, ChangeAccountView> {

    /**
     * 获取pgc列表
     */
    public void getPgcList( ) {
        if(getView()!=null){
            getView().showProgressDialog();
        }
        getModel().getPgcList().subscribe(new RxSubscriberCallBack<BaseDataResponse<List<LoginBean>>>(getView()) {

            @Override
            public void onFailed(String message) {
                if(getView()!=null) {
                    getView().dismissProgressDialog();
                }
            }

            @Override
            public void onSuccess(BaseDataResponse<List<LoginBean>> listBaseDataResponse) {
                if(getView()==null){
                    return;
                }
                getView().dismissProgressDialog();
                getView().getPgcSucc(listBaseDataResponse.getData());
            }
        });
    }
    /**
     * 获取ugc用户信息
     */
    public void searchMediainfo(String searchType, String mediaId) {
        getView().showProgressDialog();
        getModel().searchMediainfo(searchType, mediaId).subscribe(new RxSubscriberCallBack<BaseDataResponse<List<UserBean>>>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseDataResponse<List<UserBean>> listBaseDataResponse) {
                if(getView()==null){
                    return;
                }
                getView().setUserData(listBaseDataResponse.getData());
            }
        });
    }

    /**
     * 获取ugc用户信息
     */
    public void refreshToken(String refreshToken,LoginBean loginBean) {
        getView().showProgressDialog();
        getModel().refreshToken(refreshToken).subscribe(new RxSubscriberCallBack<BaseDataResponse<TokenBean>>(getView()) {

            @Override
            public void onFailed(String message) {
                if(getView()==null){
                    return;
                }
                getView().dismissProgressDialog();
                getView().setNewTokenFial(message);
            }

            @Override
            public void onSuccess(BaseDataResponse<TokenBean> listBaseDataResponse) {
                if(getView()==null){
                    return;
                }
                getView().setNewToken(listBaseDataResponse.getData(),loginBean);
            }
        });
    }

}
