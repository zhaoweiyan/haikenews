package com.lcworld.haiwainet.ui.mine.bean;

import com.google.gson.annotations.SerializedName;

/**
 * Created by 李振强 on 2018/11/25.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public class MessageDetailBean {

    /**
     * messageId : 1
     * fromUserAccount :
     * fromUserName :
     * fromUserAvatar :
     * toUser : 739506628
     * toParty :
     * toTag :
     * agentId : 112
     * title : 消息要啥标题
     * content : 验证消息
     * linkUrl :
     * material_Url :
     * messageType : 3
     * sendTime : 11-19 14:48
     * sendType :
     * isRead : n
     * contentType :
     * materialType :
     * showType :
     * status : 1
     */

    private int messageId=-1;
    private String fromUserAccount;
    private String fromUserName;
    private String fromUserAvatar;
    private String toUser;
    private String toParty;
    private String toTag;
    private String title;
    private String content;
    private String linkUrl;
    @SerializedName(value = "material_Url", alternate = {"materialUrl"})
    private String material_Url;
    private int messageType;
    private String sendTime;
    private String sendType;
    private String isRead;
    private String contentType;//1.新闻2.事件3新鲜事4活动5海客号6专题
    private String materialType;//1图片2视频3小视频
    private String showType;
    private int status;

    public String getContentId() {
        return contentId;
    }

    public void setContentId(String contentId) {
        this.contentId = contentId;
    }

    private String contentId;

    public int getMessageId() {
        return messageId;
    }

    public void setMessageId(int messageId) {
        this.messageId = messageId;
    }

    public String getFromUserAccount() {
        return fromUserAccount;
    }

    public void setFromUserAccount(String fromUserAccount) {
        this.fromUserAccount = fromUserAccount;
    }

    public String getFromUserName() {
        return fromUserName;
    }

    public void setFromUserName(String fromUserName) {
        this.fromUserName = fromUserName;
    }

    public String getFromUserAvatar() {
        return fromUserAvatar;
    }

    public void setFromUserAvatar(String fromUserAvatar) {
        this.fromUserAvatar = fromUserAvatar;
    }

    public String getToUser() {
        return toUser;
    }

    public void setToUser(String toUser) {
        this.toUser = toUser;
    }

    public String getToParty() {
        return toParty;
    }

    public void setToParty(String toParty) {
        this.toParty = toParty;
    }

    public String getToTag() {
        return toTag;
    }

    public void setToTag(String toTag) {
        this.toTag = toTag;
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getLinkUrl() {
        return linkUrl;
    }

    public void setLinkUrl(String linkUrl) {
        this.linkUrl = linkUrl;
    }

    public String getMaterial_Url() {
        return material_Url;
    }

    public void setMaterial_Url(String material_Url) {
        this.material_Url = material_Url;
    }

    public int getMessageType() {
        return messageType;
    }

    public void setMessageType(int messageType) {
        this.messageType = messageType;
    }

    public String getSendTime() {
        return sendTime;
    }

    public void setSendTime(String sendTime) {
        this.sendTime = sendTime;
    }

    public String getSendType() {
        return sendType;
    }

    public void setSendType(String sendType) {
        this.sendType = sendType;
    }

    public String getIsRead() {
        return isRead;
    }

    public void setIsRead(String isRead) {
        this.isRead = isRead;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public String getMaterialType() {
        return materialType;
    }

    public void setMaterialType(String materialType) {
        this.materialType = materialType;
    }

    public String getShowType() {
        return showType;
    }

    public void setShowType(String showType) {
        this.showType = showType;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }
}
