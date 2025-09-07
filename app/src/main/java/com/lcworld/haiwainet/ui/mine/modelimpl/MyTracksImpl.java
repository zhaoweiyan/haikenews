package com.lcworld.haiwainet.ui.mine.modelimpl;

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.mine.model.MyTracksModel;

import rx.Observable;

/**
 * Created by Administrator on 2017/11/14 0014.
 */

public class MyTracksImpl implements MyTracksModel {

    @Override
    public Observable mySign(String memberId,String latitude ,String longitude) {
        Observable observable = RetrofitUtils.getBaseAppInstance().mySign(memberId,latitude,longitude);
        return observable;
    }



}
