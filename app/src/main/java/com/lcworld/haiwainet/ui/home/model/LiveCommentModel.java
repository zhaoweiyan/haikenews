package com.lcworld.haiwainet.ui.home.model;

import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface LiveCommentModel extends MvpModel {

    Observable sendLiveMessage(String json);
    Observable getLiveHistoryMessage(int current, String liveId, int size, String barrageTypes);


}
