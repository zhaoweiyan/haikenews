package com.lcworld.haiwainet.ui.login.modelimpl;


import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.login.model.ChangePhoneModel;
import com.lcworld.haiwainet.ui.login.model.ProtocolModel;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 读报
 */

public class ProtocolImpl implements ProtocolModel {
    @Override
    public Observable getProtocol() {
        Observable observer = RetrofitUtils.getBaseAppInstance().getProtocol();
        return observer;
    }
}
