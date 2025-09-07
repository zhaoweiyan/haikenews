package com.lcworld.haiwainet.ui.home.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;
public interface ScanModel extends MvpModel {

    Observable getMediaMember(long pgcId);

}
