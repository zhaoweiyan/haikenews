package com.lcworld.haiwainet.ui.home.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface NewspapersDateModel extends MvpModel {

    Observable getDate(Boolean isHw);
    Observable getNewsPaper(String currentDate, Boolean isHw, String show_width, String show_height);

}
