package com.lcworld.haiwainet.ui.home.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 作者 lugq
 * 日期 2017/7/4.
 * 描述 附近的新鲜事
 */
public interface ReportCommentModel extends MvpModel {

    /**
     * 新闻详情
     */
    Observable newDetail(String newsId,String userId,String contentId,String categoryId,double latitude, double longitude);


    /**
     * 获取新闻评论
     * */
    Observable getNewsPost(String userId,String contentId,String contentType,String categoryId, int pageNo);

    /**
     * 附近新鲜事
     */
    Observable nearTopics(String umemberId, String longitude, String latitude, int pageNo);

    /**
     * create by lugq
     */

    /**
     * 事件轨迹列表
     */
    Observable trajectoryContents(String userid, long eventId, int topicRequired, Integer pageNo, Integer pageSize, double longitude, double latitude);

}
