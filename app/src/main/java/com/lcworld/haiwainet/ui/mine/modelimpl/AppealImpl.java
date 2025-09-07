package com.lcworld.haiwainet.ui.mine.modelimpl;

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.mine.model.AppealModel;

import rx.Observable;

/**
 * Created by Administrator on 2017/11/14 0014.
 * 用户信息
 */

public class AppealImpl implements AppealModel {

    @Override
    public Observable submitAppeal(String appealContent, String mediaType, String phone, String mediaName, String pgcEmail, String contactsPhone, String contactsName) {
        Observable observer = RetrofitUtils.getBaseAppInstance().submitAppeal(appealContent, mediaType, phone, mediaName, pgcEmail, contactsPhone, contactsName);
        return observer;
    }

}
