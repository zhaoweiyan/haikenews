package com.lcworld.haiwainet.ui.home.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 附近的新鲜事
 */
public interface ReportListModel extends MvpModel {

    Observable nearTopics(String umemberId,String longitude,String latitude,int pageNo);

    Observable mapData(String locLon, String locLat, String topLeftLon, String topLeftLat,
                       String bottomRightLon, String bottomRightLat, String scale, String days,
                       String pageNo, String pageSize);

    Observable nearbyPeople(String locLon, String locLat, String topLeftLon, String topLeftLat,
                            String bottomRightLon, String bottomRightLat, String scale, String days,
                            String pageNo, String pageSize);

    /**
     * 事件轨迹列表
     */
    Observable trajectoryContents(String userid, long eventId, int topicRequired, Integer pageNo, Integer pageSize, double longitude, double latitude);

}
