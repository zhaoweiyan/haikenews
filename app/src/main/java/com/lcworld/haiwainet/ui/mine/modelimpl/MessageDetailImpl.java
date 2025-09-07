package com.lcworld.haiwainet.ui.mine.modelimpl;

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.mine.model.MessageDetailModle;

import rx.Observable;

/**
 * Created by 李振强 on 2018/11/25.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public class MessageDetailImpl implements MessageDetailModle{
    @Override
    public Observable messageDetail(String userCode, String messagetype) {
        Observable observable = RetrofitUtils.getBaseAppInstance().messageDetail(userCode, messagetype);
        return observable;
    }

    @Override
    public Observable delete(String ids) {
        Observable observable = RetrofitUtils.getBaseAppInstance().messageDelete(ids);
        return observable;
    }
}
