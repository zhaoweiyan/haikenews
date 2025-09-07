package com.lcworld.haiwainet.ui.nearby.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * Created by JokerWan on 2018/5/28.
 * WeChat: wjc398556712
 * Function:
 */

public interface EventListModel extends MvpModel {
    //我的关注
    Observable detail(String memberId, String topicId,String longitude,String latitude);

    Observable events(String memberId,String longitude,String latitude,int pageNo);
    /**
     * 关注事件
     */
    Observable eventFollow(String memberId, long eventId, int isCollecting);
    /**
     * 事件轨迹列表
     */
    Observable trajectoryContents(String userid,long eventId, int topicRequired, Integer pageNo, Integer pageSize,double longitude,double latitude);

}
