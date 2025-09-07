package com.lcworld.haiwainet.ui.mine.modelimpl;

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.mine.model.PGCLoginModel;

import rx.Observable;


/**
 * Created by Lenovo on 2017/11/20.
 */

public class PGCLoginImpl implements PGCLoginModel {
    @Override
    public Observable getPgcLogin(String email, String password,String pgcId) {
        Observable observable = RetrofitUtils.getBaseAppInstance().getPgcLogin(email, password,pgcId);
        return observable;
    }

    @Override
    public Observable getUserInfo(String media_id) {
        Observable observer = RetrofitUtils.getBaseAppInstance().searchMediainfo("pgc", media_id);
        return observer;
    }
}
