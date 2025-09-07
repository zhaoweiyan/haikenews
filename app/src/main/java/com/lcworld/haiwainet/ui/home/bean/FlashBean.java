package com.lcworld.haiwainet.ui.home.bean;


import java.io.Serializable;

public class FlashBean implements Serializable {

    private String flashCommentId;//":31, 闪评id
    private String flashCommentContent;//":"添加两条闪评",  闪评内容
    private String flashCommentType;//":"FCT01",
    private String playStatus;//":1,
    private String userId;//":112,
    private String mediaId;//":null,
    private String pgcId;//":null,
    private String mediaType;//":null,
    private String authorName;//":null,
    private String liveId;//":null,
    private String sort;//":1,
    private String createTime;//":1592442536000,
    private String updateTime;//":1592445222000,
    private String status;//":1

    public String getFlashCommentId() {
        return flashCommentId;
    }

    public void setFlashCommentId(String flashCommentId) {
        this.flashCommentId = flashCommentId;
    }

    public String getFlashCommentContent() {
        return flashCommentContent;
    }

    public void setFlashCommentContent(String flashCommentContent) {
        this.flashCommentContent = flashCommentContent;
    }

    public String getFlashCommentType() {
        return flashCommentType;
    }

    public void setFlashCommentType(String flashCommentType) {
        this.flashCommentType = flashCommentType;
    }

    public String getPlayStatus() {
        return playStatus;
    }

    public void setPlayStatus(String playStatus) {
        this.playStatus = playStatus;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getMediaId() {
        return mediaId;
    }

    public void setMediaId(String mediaId) {
        this.mediaId = mediaId;
    }

    public String getPgcId() {
        return pgcId;
    }

    public void setPgcId(String pgcId) {
        this.pgcId = pgcId;
    }

    public String getMediaType() {
        return mediaType;
    }

    public void setMediaType(String mediaType) {
        this.mediaType = mediaType;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public String getLiveId() {
        return liveId;
    }

    public void setLiveId(String liveId) {
        this.liveId = liveId;
    }

    public String getSort() {
        return sort;
    }

    public void setSort(String sort) {
        this.sort = sort;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
