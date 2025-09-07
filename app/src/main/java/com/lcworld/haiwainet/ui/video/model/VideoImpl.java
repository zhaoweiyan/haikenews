package com.lcworld.haiwainet.ui.video.model;

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 读报
 */

public class VideoImpl implements VideoModel {
    /**
     * 栏目列表
     */
    @Override
    public Observable columnVideo() {
        Observable observer = RetrofitUtils.getBaseAppInstance().columnVideo();
        return observer;
    }

    @Override
    public Observable getRelateVideo(int current, String releaseTimeStamp, BaseSwitch baseSwitch) {
        Observable observable = RetrofitUtils.getBaseAppInstance().getRelateVideo(current,releaseTimeStamp,baseSwitch);
        return observable;
    }

}
