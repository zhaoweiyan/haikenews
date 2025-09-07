package com.lcworld.haiwainet.ui.video.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface SmallVideoModel extends MvpModel {
    Observable smallVideo(String mid);
}
