package com.lcworld.haiwainet.ui.video.model;

import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface VideoModel extends MvpModel {

    /**
     * 查询首页栏目
     */
    Observable columnVideo();
    Observable getRelateVideo(int current, String releaseTimeStamp, BaseSwitch baseSwitch);
}
