package com.lcworld.haiwainet.ui.home.modelimpl;


import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.home.model.ReportListModel;

import rx.Observable;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 附近的新鲜事
 */

public class ReportListImpl implements ReportListModel {

    /**
     * 附近新鲜事
     */
    @Override
    public Observable nearTopics(String umemberId,String longitude,String latitude,int pageNo) {
        Observable observer = RetrofitUtils.getBaseAppInstance().nearTopics(umemberId,longitude,latitude,pageNo);
        return observer ;
    }

    @Override
    public Observable mapData(String locLon, String locLat, String topLeftLon, String topLeftLat, String bottomRightLon, String bottomRightLat, String scale, String days, String pageNo, String pageSize) {
        Observable observer = RetrofitUtils.getBaseAppInstance().mapIndex("",locLon, locLat, topLeftLon, topLeftLat,
                bottomRightLon, bottomRightLat, scale, days,
                pageNo, pageSize);
        return observer;
    }

    @Override
    public Observable nearbyPeople(String locLon, String locLat, String topLeftLon, String topLeftLat, String bottomRightLon, String bottomRightLat, String scale, String days, String pageNo, String pageSize) {
        Observable observer = RetrofitUtils.getBaseAppInstance().mapIndex("",locLon, locLat, topLeftLon, topLeftLat,
                bottomRightLon, bottomRightLat, scale, days,
                pageNo, pageSize);
        return observer;
    }

    /**
     * 事件轨迹
     */
    @Override
    public Observable trajectoryContents(String userid, long eventId, int topicRequired, Integer pageNo, Integer pageSize,double longitude,double latitude) {
        return RetrofitUtils.getBaseAppInstance().trajectoryContents(userid,eventId, topicRequired, pageNo, pageSize,longitude,latitude);
    }
}
