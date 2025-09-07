package com.lcworld.haiwainet.ui.home.model;

import android.app.Activity;

import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface RecommendModel extends MvpModel {

    Observable getRecommendVideoTop();
    Observable getSpecialVideo(int pageNo, int pageSize,String sort);
    /**
     * 推荐
     */
    Observable recommendVideo(int  current,  String lastTime,int recommendCode, int action);
    Observable recommendList(Activity acitity, int current, int action,String lastTime,int recommendCode);
    Observable recommendTop(int recommendCode);

    Observable ad(int advertCode);
    Observable adRecommend();
    Observable getAdVert(int id);
    Observable queryOtherNews(int pageNum, String contentType, String channelId,String columnId,String word, String circleId, String sort, String mediaId,String mediaType, BaseSwitch baseSwitch);

    Observable adPaper(int advertCode,float ratio);
}
