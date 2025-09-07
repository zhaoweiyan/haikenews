package com.lcworld.haiwainet.ui.home.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 专题
 */
public interface SpecialModel extends MvpModel {

    /**
     * 专题详情
     */
    Observable categoryDetail(String specialId);

    /**
     * 专题查看更多
     *
     * @return
     */
    Observable moreNews(String specialCode, int pageNo, int size);

}
