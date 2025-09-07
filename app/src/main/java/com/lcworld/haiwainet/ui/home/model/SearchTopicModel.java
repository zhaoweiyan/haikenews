package com.lcworld.haiwainet.ui.home.model;

import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 新鲜事搜索
 */
public interface SearchTopicModel extends SearchBaseModel {

    /**
     * 描述 新鲜事搜索
     */
    Observable  queryOtherNews(int pageNum, String contentType,  String word,  BaseSwitch baseSwitch);


}
