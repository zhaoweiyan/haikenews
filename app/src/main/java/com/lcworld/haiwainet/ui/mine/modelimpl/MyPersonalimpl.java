package com.lcworld.haiwainet.ui.mine.modelimpl;

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.mine.model.MyPersonalModel;

import rx.Observable;

/**
 * Created by Lenovo on 2017/11/23.
 */

public class MyPersonalimpl implements MyPersonalModel {

    @Override
    public Observable getUserInfo(String mediaType, String media_id) {
        Observable observer = RetrofitUtils.getBaseAppInstance().searchMediainfo(mediaType, media_id);
        return observer;
    }

    @Override
    public Observable getAuthorizationBinding(String loginType, String thirdCode, String thirdToken) {
        Observable observable = RetrofitUtils.getBaseAppInstance().getAuthorizationBinding(loginType, thirdCode, thirdToken);
        return observable;
    }

    @Override
    public Observable getAuthorizationRelieve(String loginType) {
        Observable observable = RetrofitUtils.getBaseAppInstance().getAuthorizationRelieve(loginType);
        return observable;
    }

    @Override
    public Observable getAuthorizationList() {
        Observable observable = RetrofitUtils.getBaseAppInstance().getAuthorizationList();
        return observable;
    }


    @Override
    public Observable thirdpartlogin(String type, String thirdCode, String weiboToken) {
        Observable observer = RetrofitUtils.getBaseAppInstance().thirdpartlogin2(type, thirdCode, weiboToken);
        return observer;
    }

    @Override
    public Observable message() {
        Observable observable = RetrofitUtils.getBaseAppInstance().message();
        return observable;
    }
}
