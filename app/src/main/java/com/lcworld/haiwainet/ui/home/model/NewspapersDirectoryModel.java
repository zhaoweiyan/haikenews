package com.lcworld.haiwainet.ui.home.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface NewspapersDirectoryModel extends MvpModel {

    Observable getDirectorylist(String currentDate,String show_width,String show_height);

    Observable getHWDirectorylist(String currentDate,String show_width,String show_height);

}
