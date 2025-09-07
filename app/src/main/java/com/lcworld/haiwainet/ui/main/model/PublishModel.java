package com.lcworld.haiwainet.ui.main.model;

import com.lcworld.haiwainet.ui.main.bean.PublishRequestBean;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface PublishModel extends MvpModel {

    Observable publish(PublishRequestBean publishRequestBean);

    Observable putImage(String[] files,Boolean isCompress);

    Observable getMyCircle(int current);

    Observable getAllCircle(String searchName,int current);


}
