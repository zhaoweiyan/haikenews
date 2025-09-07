package com.lcworld.haiwainet.ui.home.model;

import android.app.Activity;

import com.lcworld.haiwainet.framework.bean.LikeRequestBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface LiveModel extends MvpModel {
    Observable ad(int advertCode);
    Observable queryLiveNews(int pageNum, int size,String contentType, String ids, BaseSwitch baseSwitch);
    Observable getMessageSubrecords(String contentCode, String contentType, String noticeMethod, String reasonCode, String status);
    Observable saveConcern(String followedMediaId, String followedPgcId, String followType, String followedMediaType);

    Observable getLikes(LikeRequestBean likeOrCommentBean);
}
