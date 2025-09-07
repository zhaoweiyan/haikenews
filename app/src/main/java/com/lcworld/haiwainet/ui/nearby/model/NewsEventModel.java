package com.lcworld.haiwainet.ui.nearby.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * 事件聚合
 */
public interface NewsEventModel extends MvpModel {

    /**
     * 事件追踪
     *
     * @param topLeftLon
     * @param topLeftLat
     * @param bottomRightLon
     * @param bottomRightLat
     * @param days
     * @return
     */
    Observable eventContents(String memberId, double topLeftLon, double topLeftLat, double bottomRightLon, double bottomRightLat, int days);

    /**
     * 事件轨迹
     *
     * @return
     */
    Observable trajectoryContents(String memberId,long eventId, int topicRequired, Integer pageNo, Integer pageSize,double longtitude,double latitude);

    Observable eventFollow(String memberId, long eventId, int isCollecting);
}
