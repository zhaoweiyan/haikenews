package com.lcworld.haiwainet.ui.home.model;

import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 综合新闻搜索
 */
public interface SearchNewsModel extends SearchBaseModel {

    /**
     * 综合新闻搜索
     */
    Observable  queryOtherNews(int pageNum, String contentType,  String word,   String sort,BaseSwitch baseSwitch);

    Observable searchHaiKeHao(String searchType,String word, int pageNo) ;

}
