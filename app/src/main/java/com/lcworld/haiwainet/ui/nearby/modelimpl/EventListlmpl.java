package com.lcworld.haiwainet.ui.nearby.modelimpl;

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.nearby.model.EventListModel;

import rx.Observable;

/**
 * Created by JokerWan on 2018/5/28.
 * WeChat: wjc398556712
 * Function:
 */

public class EventListlmpl implements EventListModel{

    @Override
    public Observable events(String memberId,String longitude,String latitude,int pageNo) {
        Observable observable = RetrofitUtils.getBaseAppInstance().concernTopics(memberId,longitude,latitude,pageNo);
        return observable;
    }
    /**
     * 评论
     */
    @Override
    public Observable detail(String memberId, String topicId,String longitude,String latitude) {
        Observable observable = RetrofitUtils.getBaseAppInstance().detail(memberId, topicId,longitude,latitude);
        return observable;
    }

    /**
     * 关注事件
     */
    @Override
    public Observable eventFollow(String memberId, long eventId, int isCollecting) {
        return RetrofitUtils.getBaseAppInstance().eventFollow(memberId, eventId, isCollecting);
    }

    /**
     * 事件轨迹
     */
    @Override
    public Observable trajectoryContents(String userid, long eventId, int topicRequired, Integer pageNo, Integer pageSize,double longitude,double latitude) {
        return RetrofitUtils.getBaseAppInstance().trajectoryContents(userid,eventId, topicRequired, pageNo, pageSize,longitude,latitude);
    }

}
