package com.lcworld.haiwainet.ui.home.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 专题
 */
public interface SpecialNewsModel extends MvpModel {

    /**
     * 专题更多
     */
    Observable contentsBycategoryId(String categoryId,int pageNo);


}
