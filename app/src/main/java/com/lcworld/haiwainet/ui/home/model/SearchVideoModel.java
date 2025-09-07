package com.lcworld.haiwainet.ui.home.model;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 视频搜索
 */
public interface SearchVideoModel extends SearchBaseModel {

    /**
     * 描述 视频搜索
     */
    Observable searchVideos(String userId, String searchType,String longitude,String latitude,String orderBy,int pageNo,int pageSize,String str);

    /**
     * 新闻不感兴趣
     */
    Observable newUninterested(String memberId, String contentId,String ids,String keywords);


}
