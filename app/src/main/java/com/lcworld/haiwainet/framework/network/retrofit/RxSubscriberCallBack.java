package com.lcworld.haiwainet.framework.network.retrofit;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;

import java.lang.ref.WeakReference;

import mvp.cn.common.MvpView;

public abstract class RxSubscriberCallBack<T extends BaseResponse> extends RxSubscriber<T> {


    private WeakReference<MvpView> reference;

    public RxSubscriberCallBack(MvpView mvpView) {
        if (mvpView != null){
            reference = new WeakReference<MvpView>(mvpView);
        }
    }

    @Override
    public void onCompleted() {
        super.onCompleted();
//        if (reference != null && reference.get() != null){
//            LogUtils.d("dismissProgressDialog 4");
//            reference.get().dismissProgressDialog();
//        }
    }

    @Override
    public void _onError(String msg) {
        if (reference != null && reference.get() != null){
            reference.get().dismissProgressDialog();
        }
        String strText = StringUtil.setStrText(msg);
        if (!strText.contains("Index: 0, Size: 0")) {
            if (!"1203".equals(strText)&&!strText.contains("1202")&&!strText.contains("1205")&&!strText.contains("401")) {
                ToastUtil.showShort(StringUtil.setStrText(msg));
            }
            onFailed(StringUtil.setStrText(msg));
        }
    }

    @Override
    public void _onNext(T t) {
        if (reference != null && reference.get() != null) {
            reference.get().dismissProgressDialog();
        }
        /**
         * 解决 lenght==0   index==0  的提示
         */
        onSuccess(t);
    }

    public abstract void onFailed(String message);

    public abstract void onSuccess(T t);
}
