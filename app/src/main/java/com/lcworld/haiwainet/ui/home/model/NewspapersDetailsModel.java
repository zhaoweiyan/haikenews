package com.lcworld.haiwainet.ui.home.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface NewspapersDetailsModel extends MvpModel {

    Observable getdetail(String timestamp,String articleid) ;

    Observable getHwdetail(String timestamp,String articleid) ;

}
