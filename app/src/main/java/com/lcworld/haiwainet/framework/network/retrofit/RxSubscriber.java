package com.lcworld.haiwainet.framework.network.retrofit;

import com.lcworld.haiwainet.framework.network.BaseResponse;

import java.net.SocketTimeoutException;
import java.net.UnknownHostException;

import rx.Subscriber;

public abstract class RxSubscriber<T extends BaseResponse> extends Subscriber<T> {

    @Override
    public void onCompleted() {
    }

    @Override
    public void onError(Throwable e) {
        e.printStackTrace();

        String msg = "";
        if (e instanceof UnknownHostException) {
            msg = "没有网络...";
        } else if (e instanceof SocketTimeoutException) {
            // 超时
            msg = "超时...";
        } else {
            msg = e.getMessage();
            /**
             * 彬总的意思，最好使用文字提示，类似网络异常、系统异常之类
             */
//            msg = "系统异常";
        }
        _onError(msg);
    }

    @Override
    public void onNext(T t) {

        if (t == null) {
            _onError("请求无数据");
        }
        if (t != null && !"200".equals(t.getCode())) {
            if ("1203".equals(t.getCode())) {
                _onError("1203");
            } else if ("1202".equals(t.getCode()) || "1205".equals(t.getCode())) {
                _onError(t.getCode() + "@#%ABC" + t.getMessage());
            } else {
                _onError(t.getMessage());
            }
        } else {
            _onNext(t);
        }

    }

    public abstract void _onNext(T t);

    public abstract void _onError(String msg);
}
