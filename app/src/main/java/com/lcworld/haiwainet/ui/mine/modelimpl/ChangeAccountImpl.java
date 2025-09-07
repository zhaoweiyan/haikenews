package com.lcworld.haiwainet.ui.mine.modelimpl;

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.mine.model.ChangeAccountModel;

import rx.Observable;


/**
 * Created by Lenovo on 2017/11/20.
 */

public class ChangeAccountImpl implements ChangeAccountModel {
    @Override
    public Observable getPgcList( ) {
        Observable observable = RetrofitUtils.getBaseAppInstance().getPgcList();
        return observable;
    }

    @Override
    public Observable searchMediainfo(String searchType, String mediaId) {
        Observable observable = RetrofitUtils.getBaseAppInstance().searchMediainfo(searchType, mediaId);
        return observable;
    }

    @Override
    public Observable refreshToken(String refreshToken) {
        Observable observable = RetrofitUtils.getBaseAppInstance().refreshToken(refreshToken);
        return observable;
    }

    @Override
    public Observable getPgcLogin(String email,String password,String pgcId) {
        Observable observable = RetrofitUtils.getBaseAppInstance().getPgcLogin(email,password, pgcId);
        return observable;
    }
}
