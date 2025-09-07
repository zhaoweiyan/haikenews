package com.lcworld.haiwainet.ui.mine.modelimpl;

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.mine.model.MyHistoryModel;

import rx.Observable;

/**
 * Created by Lenovo on 2017/11/20.
 */

public class MyHistoryimpl implements MyHistoryModel {

    @Override
    public Observable getMyHistoryData(int current, int size, String relatedType) {
        Observable observable = RetrofitUtils.getBaseAppInstance().getMyHistoryData(current, size, relatedType);
        return observable;
    }

    @Override
    public Observable deleteMyHistoryData(String ids) {
        Observable observable = RetrofitUtils.getBaseAppInstance().deleteMyHistoryData(ids);
        return observable;
    }
}
