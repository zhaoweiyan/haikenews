package com.lcworld.haiwainet.event;

/**
 * Author      : <Dr_dong>
 * Date        : 2018/10/12
 * Description : 刷新关系
 */
public class LikeCircleEvent {

    public String circleId;
    public int  isLike;

    /**
     * 本来是圈子详情页喜欢发送消息更新圈子列表的eventbus
     * 但是因为查看全部也有发送消息的需求，所以，也发消息，只是他发的圈子id用-1区分，方便根据圈子id在列表页做不同的操作
     * @param circleId
     * @param isLike
     */
    public LikeCircleEvent(String circleId, int isLike) {
        this.circleId = circleId;
        this.isLike = isLike;
    }
}
