package com.lcworld.haiwainet.ui.mine.modelimpl;

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.mine.model.MyVideoModel;

import java.util.List;

import rx.Observable;

public class MyVideoImpl implements MyVideoModel {
    @Override
    public Observable myVideo(String media_id, int pageNum, String status, int pageSize) {
        Observable observer = RetrofitUtils.getBaseAppInstance().myVideo(media_id, pageNum, status, pageSize);
        return observer;
    }

    @Override
    public Observable deleteMyVideo(List<String> mids) {
        Observable observer =null;
        return observer;
    }
}
