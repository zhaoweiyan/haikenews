package com.lcworld.haiwainet.ui.mine.bean;

import java.io.Serializable;

public class FavoriteBehaviorBean implements Serializable {
    /**
     * 用户id
     */
    private String memberId;
    /**
     * 内容 新闻或事件等内容的id
     */
    private String contentId;

    /**
     * 内容类型 0 新闻 ,1 帖子（新鲜事）, 2 评论, 3 事件
     */
    private Integer contentType;

    /**
     * 用户行为类型 0 查看， 1 点赞 ，2 收藏，3评论，4爆料，5不感兴趣
     */
    private Integer behaviorType;

    /**
     * 操作的值 0 取消（取消收藏、取消关注等）, 1 确认（收藏、关注等）
     */
    private Integer behaviorValue;

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public String getContentId() {
        return contentId;
    }

    public void setContentId(String contentId) {
        this.contentId = contentId;
    }

    public Integer getContentType() {
        return contentType;
    }

    public void setContentType(Integer contentType) {
        this.contentType = contentType;
    }

    public Integer getBehaviorType() {
        return behaviorType;
    }

    public void setBehaviorType(Integer behaviorType) {
        this.behaviorType = behaviorType;
    }

    public Integer getBehaviorValue() {
        return behaviorValue;
    }

    public void setBehaviorValue(Integer behaviorValue) {
        this.behaviorValue = behaviorValue;
    }
}
