package com.lcworld.haiwainet.ui.home.modelimpl;


import android.app.Activity;

import com.lcworld.haiwainet.framework.bean.LikeRequestBean;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.home.model.LiveModel;
import com.lcworld.haiwainet.ui.home.model.RecommendModel;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 推荐页
 */

public class LiveImpl implements LiveModel {


    @Override
    public Observable ad(int advertCode) {
        Observable observer = RetrofitUtils.getBaseAppInstance().ad(advertCode);
        return observer;
    }

    @Override
    public Observable queryLiveNews(int pageNum,int size, String contentType, String ids, BaseSwitch baseSwitch) {
        Observable observer = RetrofitUtils.getBaseAppInstance().queryLiveNews(pageNum, size, contentType,ids,baseSwitch);
        return observer;
    }

    @Override
    public Observable getMessageSubrecords(String contentCode, String contentType, String noticeMethod, String reasonCode, String status) {
        Observable observer = RetrofitUtils.getBaseAppInstance().getMessageSubrecords( contentCode,  contentType,  noticeMethod,  reasonCode,  status);
        return observer;
    }

    @Override
    public Observable saveConcern(String followedMediaId, String followedPgcId, String followType, String followedMediaType) {
        Observable observer = RetrofitUtils.getBaseAppInstance().saveConcern(  followedMediaId,  followedPgcId,  followType,  followedMediaType);
        return observer;
    }

    @Override
    public Observable getLikes(LikeRequestBean likeOrCommentBean) {
        Observable observable = RetrofitUtils.getBaseAppInstance().up(likeOrCommentBean);
        return observable;
    }
}
