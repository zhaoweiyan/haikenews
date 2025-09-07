package com.lcworld.haiwainet.ui.home.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 新闻详情
 */
public interface FirstTimeModel extends MvpModel {

    /**
     * 第一时间列表
     */
    Observable firstTimeList(String templateCode,int current);
    /**
     * 快讯
     */
    Observable alertsList(String templateCode, long startSendTime, long endSendTime);


    /**
     *  第一时间推荐图
     */
    Observable firstTimeFigure(String advertCode);
}
