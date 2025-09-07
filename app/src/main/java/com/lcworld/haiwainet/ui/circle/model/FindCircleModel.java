package com.lcworld.haiwainet.ui.circle.model;

import com.lcworld.haiwainet.ui.nearby.listener.CollectListener;

import mvp.cn.rx.MvpModel;
import rx.Observable;

public interface FindCircleModel extends MyCircleModel {

    /**
     * 左边目录右边圈子
     *
     * @return
     */

    Observable getCircle(int pageNo, int pageSize, String parentId);

    /**
     * r
     * 右边圈子
     *
     * @return
     */
    Observable getAllCircle(String searchName,int current);
    /**
     * 喜欢
     *
     * @return
     */
    Observable newsCollection(String contentCode, String contentType, int behaviorValue, String relatedMediaId, String relatedMediaType, String relatedPgcId);

}
