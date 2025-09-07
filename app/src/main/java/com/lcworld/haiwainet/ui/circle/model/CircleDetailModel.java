package com.lcworld.haiwainet.ui.circle.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

public interface CircleDetailModel extends MvpModel {
    /**
     * 圈子详情
     *
     * @return
     */
    Observable getCircleDetail(String  circleId);
    /**
     * r
     * 关注圈子
     *
     * @return
     */
    Observable joinCircle(String circleId,String followType);

}
