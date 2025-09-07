package com.lcworld.haiwainet.framework.bean;

import com.lcworld.haiwainet.ui.video.bean.CategoryBean;

import java.util.List;

public class SensorsShareBean {

    private String contentID;//内容ID
    private String operationType;//操作类型
    private String shareWay;//分享方式
    private String contentType;//内容类别
    private long publishTime;//发布时间
    private String createTime;//发布时间
    private String contentTitle;//内容标题
    private String author_mediaId;//内容标题
    private String author_pgcId;//内容标题
    private String author_type;//内容标题
    private String author_medianame;//内容标题


    /**
     * 接收后台返的sensorType:
     * 爆料 1   新鲜事 2   活动 3     小视频 4
     * 视觉 5   专题 6     图文 7     图集 8     话题 9
     * 评论 10  外链 11    事件 12    用户 13
     */
    private String sensorType="";//展示类别-数字(润园返回的是字符串)
    private String contentShowType;//阅读类别
    private String content_category;//展示类别    -暂时与上面的重合  -0319威岩-皙皙-润远

    private List<String> contentChannel;//内容频道
    private List<String> channelName;//内容频道
    private List<CategoryBean> contentTag;//内容标签

    public String getContent_category() {
        return content_category;
    }

    public void setContent_category(String content_category) {
        this.content_category = content_category;
    }

    public String getContentID() {
        return contentID;
    }

    public void setContentID(String contentID) {
        this.contentID = contentID;
    }

    public String getOperationType() {
        return operationType;
    }

    public void setOperationType(String operationType) {
        this.operationType = operationType;
    }

    public String getShareWay() {
        return shareWay;
    }

    public void setShareWay(String shareWay) {
        this.shareWay = shareWay;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public long getPublishTime() {
        return publishTime;
    }

    public void setPublishTime(long publishTime) {
        this.publishTime = publishTime;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getContentTitle() {
        return contentTitle;
    }

    public void setContentTitle(String contentTitle) {
        this.contentTitle = contentTitle;
    }

    public String getAuthor_mediaId() {
        return author_mediaId;
    }

    public void setAuthor_mediaId(String author_mediaId) {
        this.author_mediaId = author_mediaId;
    }

    public String getAuthor_pgcId() {
        return author_pgcId;
    }

    public void setAuthor_pgcId(String author_pgcId) {
        this.author_pgcId = author_pgcId;
    }

    public String getAuthor_type() {
        return author_type;
    }

    public void setAuthor_type(String author_type) {
        this.author_type = author_type;
    }

    public String getSensorType() {
        return sensorType;
    }

    public String getAuthor_medianame() {
        return author_medianame;
    }

    public void setAuthor_medianame(String author_medianame) {
        this.author_medianame = author_medianame;
    }

    public void setSensorType(String sensorType) {
        this.sensorType = sensorType;
    }

    public String getContentShowType() {
        return contentShowType;
    }

    public void setContentShowType(String contentShowType) {
        this.contentShowType = contentShowType;
    }

    public List<String> getContentChannel() {
        return contentChannel;
    }

    public void setContentChannel(List<String> contentChannel) {
        this.contentChannel = contentChannel;
    }

    public List<String> getChannelName() {
        return channelName;
    }

    public void setChannelName(List<String> channelName) {
        this.channelName = channelName;
    }

    public List<CategoryBean> getContentTag() {
        return contentTag;
    }

    public void setContentTag(List<CategoryBean> contentTag) {
        this.contentTag = contentTag;
    }
}
