package com.lcworld.haiwainet.ui.home.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * Created by 李振强 on 2018/12/3.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public interface SearchBaseModel extends MvpModel {

    /**
     * 搜索历史/热词推荐
     */
    Observable searchHotWordData();

}
