package com.lcworld.haiwainet.ui.home.model;

import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import mvp.cn.rx.MvpModel;
import rx.Observable;

public interface StudyAbroadModel extends MvpModel {
    Observable queryOtherNews(int pageNum, String contentType, String channelId,String columnId, BaseSwitch baseSwitch);

    /**
     * 轮播图
     *
     * @param advertCode
     * @return
     */
    Observable ad(int advertCode);

    /**
     * 子频道
     *
     * @param channelCode
     * @return
     */
    Observable childChannel(String channelCode);

    /**
     * 慕课
     *
     * @param channelCode
     * @return
     */
    Observable moocs(String channelCode);
}
