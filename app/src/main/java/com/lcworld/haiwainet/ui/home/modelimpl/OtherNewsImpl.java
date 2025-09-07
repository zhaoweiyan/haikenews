package com.lcworld.haiwainet.ui.home.modelimpl;


import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.home.model.OtherNewsModel;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 读报
 */

public class OtherNewsImpl implements OtherNewsModel {

    @Override
    public Observable queryOtherNews(int pageNum, String contentType, String channelId, String columnId, String word, String circleId, String sort, String mediaId, String mediaType, BaseSwitch baseSwitch) {
        Observable observer = RetrofitUtils.getBaseAppInstance().queryAllType(pageNum, contentType, channelId,columnId, word, circleId, sort, "", mediaId, mediaType,baseSwitch);
        return observer;
    }

    @Override
    public Observable queryHotCircle(int pageNum, String circleId, String sort, BaseSwitch baseSwitch) {
        Observable observer = RetrofitUtils.getBaseAppInstance().queryHotCircle(pageNum, circleId, sort, "", baseSwitch);
        return observer;
    }
    public Observable advertOut(String channelId) {
        Observable observer = RetrofitUtils.getBaseAppInstance().advertOut(channelId);
        return observer;
    }


    @Override
    public Observable queryHotNews(int pageNo, int pageSize, double currentLongitude, double currentLatitude) {
        return RetrofitUtils.getBaseAppInstance().hotNewsSelect(pageNo, pageSize, currentLongitude, currentLatitude);
    }

    @Override
    public Observable queryMySmallVideo(int pageNum, String contentType) {
        return RetrofitUtils.getBaseAppInstance().mySmallVideo(pageNum, contentType);
    }

}
