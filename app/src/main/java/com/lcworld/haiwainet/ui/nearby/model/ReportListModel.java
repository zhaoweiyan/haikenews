package com.lcworld.haiwainet.ui.nearby.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 附近的新鲜事
 */
public interface ReportListModel extends MvpModel {

    Observable nearPeoples(String umemberId, String longitude, String latitude, String address, int pageNo);

    Observable nearTopics(String umemberId, String longitude, String latitude, int pageNo);

    Observable mapData(String locLon, String locLat, String topLeftLon, String topLeftLat,
                       String bottomRightLon, String bottomRightLat, String scale, String days,
                       String pageNo, String pageSize);

    Observable nearbyPeople(String locLon, String locLat, String topLeftLon, String topLeftLat,
                            String bottomRightLon, String bottomRightLat, String scale, String days,
                            String pageNo, String pageSize);

}
