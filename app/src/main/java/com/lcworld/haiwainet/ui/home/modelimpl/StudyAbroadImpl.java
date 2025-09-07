package com.lcworld.haiwainet.ui.home.modelimpl;

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.home.model.StudyAbroadModel;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import rx.Observable;

public class StudyAbroadImpl implements StudyAbroadModel {
    @Override
    public Observable queryOtherNews(int pageNum, String contentType, String channelId,String columnId, BaseSwitch baseSwitch) {
        return RetrofitUtils.getBaseAppInstance().queryAllType(pageNum, contentType, channelId, columnId,"", "","","", baseSwitch);
    }

    @Override
    public Observable ad(int advertCode) {
        Observable observer = RetrofitUtils.getBaseAppInstance().ad(advertCode);
        return observer;
    }

    @Override
    public Observable childChannel(String channelCode) {
        return RetrofitUtils.getBaseAppInstance().childChannel(channelCode);
    }

    @Override
    public Observable moocs(String channelCode) {
        return null;
    }
}
