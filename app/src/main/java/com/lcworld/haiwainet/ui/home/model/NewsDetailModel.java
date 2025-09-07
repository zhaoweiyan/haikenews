package com.lcworld.haiwainet.ui.home.model;

import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 新闻详情
 */
public interface NewsDetailModel extends MvpModel {
    Observable recommendVideoList(int current,int size,String contentCode,String contentType);

}
