package com.lcworld.haiwainet.ui.mine.bean;

/**
 * Created by 李振强 on 2018/11/23.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public class MessageCountBean {

    /**
     * templateCode : 3
     * templateName : 评论回复
     * unread : 1
     * messageType : 3
     * title : 评论的标题
     * content : 评论消息
     * sendTime : 2018-11-20 11:00:31.0
     */

    private String templateCode;
    private String templateName;
    private int unread;
    private String messageType;
    private String title;
    private String content;
    private long sendTime = 0l;
    private String templateContent;
    private String materialUrl;
    //收到的赞
    private String messageId;
    private String messageTitle;
    private String fromMediaId;
    private String fromUserId;
    private String fromPgcId;
    private String fromMediaType;
    private String fromUserAvatar;
    private String fromUserName;//海客号马甲号名称

    private String fromPgcName;//海客号名称
    private String fromPgcAvatar;//海客号头像

    private String fromIsIdentification;

    private String toUserId;
    private String toMediaId;
    private String toPgcId;
    private String toMediaType;
    private String toParty;
    private String sendType;
    private String materialType;
    private String showType;
    private String toTag;
    private String agentId;
    private String contentType;
    private String linkUrl;
    private String contentCode;
    private String sourceContent;
    private String sourceContentCode;
    private String sourceContentType;
    private String sourceTitle;
    private String sourceCover;
    private String isRead;
    private int status;
    private String location;
    private int templateId;
    private String productCode;
    public int isUp;
    private String replyContent;
    private String replyCode;
    private String commentCode;
    private String commentType;
    private String commentContent;
    private String followType;
    private boolean isSelect;
    private String isH5;
    private String sourceMediaId;
    private String sourceMediaType;
    private String sourcePgcId;
    private String sourceMediaName;
    private String sourceMediaIcon;

    public String getIsH5() {
        return isH5;
    }

    public void setIsH5(String isH5) {
        this.isH5 = isH5;
    }

    public String getFromPgcAvatar() {
        return fromPgcAvatar;
    }

    public void setFromPgcAvatar(String fromPgcAvatar) {
        this.fromPgcAvatar = fromPgcAvatar;
    }

    public String getFromPgcName() {
        return fromPgcName;
    }

    public void setFromPgcName(String fromPgcName) {
        this.fromPgcName = fromPgcName;
    }

    public String getFromIsIdentification() {
        return fromIsIdentification;
    }

    public void setFromIsIdentification(String fromIsIdentification) {
        this.fromIsIdentification = fromIsIdentification;
    }

    public String getTemplateCode() {
        return templateCode;
    }

    public void setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
    }

    public String getTemplateName() {
        return templateName;
    }

    public void setTemplateName(String templateName) {
        this.templateName = templateName;
    }

    public int getUnread() {
        return unread;
    }

    public void setUnread(int unread) {
        this.unread = unread;
    }

    public String getMessageType() {
        return messageType;
    }

    public void setMessageType(String messageType) {
        this.messageType = messageType;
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

    public long getSendTime() {
        return sendTime;
    }

    public void setSendTime(long sendTime) {
        this.sendTime = sendTime;
    }

    public String getTemplateContent() {
        return templateContent;
    }

    public void setTemplateContent(String templateContent) {
        this.templateContent = templateContent;
    }

    public String getMaterialUrl() {
        return materialUrl;
    }

    public void setMaterialUrl(String materialUrl) {
        this.materialUrl = materialUrl;
    }

    public String getMessageId() {
        return messageId;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public String getMessageTitle() {
        return messageTitle;
    }

    public void setMessageTitle(String messageTitle) {
        this.messageTitle = messageTitle;
    }

    public String getFromMediaId() {
        return fromMediaId;
    }

    public void setFromMediaId(String fromMediaId) {
        this.fromMediaId = fromMediaId;
    }

    public String getFromUserId() {
        return fromUserId;
    }

    public void setFromUserId(String fromUserId) {
        this.fromUserId = fromUserId;
    }

    public String getFromPgcId() {
        return fromPgcId;
    }

    public void setFromPgcId(String fromPgcId) {
        this.fromPgcId = fromPgcId;
    }

    public String getFromMediaType() {
        return fromMediaType;
    }

    public void setFromMediaType(String fromMediaType) {
        this.fromMediaType = fromMediaType;
    }

    public String getFromUserAvatar() {
        return fromUserAvatar;
    }

    public void setFromUserAvatar(String fromUserAvatar) {
        this.fromUserAvatar = fromUserAvatar;
    }

    public String getFromUserName() {
        return fromUserName;
    }

    public void setFromUserName(String fromUserName) {
        this.fromUserName = fromUserName;
    }

    public String getToUserId() {
        return toUserId;
    }

    public void setToUserId(String toUserId) {
        this.toUserId = toUserId;
    }

    public String getToMediaId() {
        return toMediaId;
    }

    public void setToMediaId(String toMediaId) {
        this.toMediaId = toMediaId;
    }

    public String getToPgcId() {
        return toPgcId;
    }

    public void setToPgcId(String toPgcId) {
        this.toPgcId = toPgcId;
    }

    public String getToMediaType() {
        return toMediaType;
    }

    public void setToMediaType(String toMediaType) {
        this.toMediaType = toMediaType;
    }

    public String getToParty() {
        return toParty;
    }

    public void setToParty(String toParty) {
        this.toParty = toParty;
    }

    public String getSendType() {
        return sendType;
    }

    public void setSendType(String sendType) {
        this.sendType = sendType;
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

    public String getToTag() {
        return toTag;
    }

    public void setToTag(String toTag) {
        this.toTag = toTag;
    }

    public String getAgentId() {
        return agentId;
    }

    public void setAgentId(String agentId) {
        this.agentId = agentId;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public String getLinkUrl() {
        return linkUrl;
    }

    public void setLinkUrl(String linkUrl) {
        this.linkUrl = linkUrl;
    }

    public String getContentCode() {
        return contentCode;
    }

    public void setContentCode(String contentCode) {
        this.contentCode = contentCode;
    }

    public String getSourceContent() {
        return sourceContent;
    }

    public void setSourceContent(String sourceContent) {
        this.sourceContent = sourceContent;
    }

    public String getSourceContentCode() {
        return sourceContentCode;
    }

    public void setSourceContentCode(String sourceContentCode) {
        this.sourceContentCode = sourceContentCode;
    }

    public String getSourceContentType() {
        return sourceContentType;
    }

    public void setSourceContentType(String sourceContentType) {
        this.sourceContentType = sourceContentType;
    }

    public String getSourceTitle() {
        return sourceTitle;
    }

    public void setSourceTitle(String sourceTitle) {
        this.sourceTitle = sourceTitle;
    }

    public String getSourceCover() {
        return sourceCover;
    }

    public void setSourceCover(String sourceCover) {
        this.sourceCover = sourceCover;
    }

    public String getIsRead() {
        return isRead;
    }

    public void setIsRead(String isRead) {
        this.isRead = isRead;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getTemplateId() {
        return templateId;
    }

    public void setTemplateId(int templateId) {
        this.templateId = templateId;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public int getIsUp() {
        return isUp;
    }

    public void setIsUp(int isUp) {
        this.isUp = isUp;
    }

    public String getReplyContent() {
        return replyContent;
    }

    public void setReplyContent(String replyContent) {
        this.replyContent = replyContent;
    }

    public String getReplyCode() {
        return replyCode;
    }

    public void setReplyCode(String replyCode) {
        this.replyCode = replyCode;
    }

    public String getCommentCode() {
        return commentCode;
    }

    public void setCommentCode(String commentCode) {
        this.commentCode = commentCode;
    }

    public String getCommentType() {
        return commentType;
    }

    public void setCommentType(String commentType) {
        this.commentType = commentType;
    }

    public String getCommentContent() {
        return commentContent;
    }

    public void setCommentContent(String commentContent) {
        this.commentContent = commentContent;
    }

    public boolean isSelect() {
        return isSelect;
    }

    public void setSelect(boolean select) {
        isSelect = select;
    }

    public String getFollowType() {
        return followType;
    }

    public void setFollowType(String followType) {
        this.followType = followType;
    }

    public String getSourceMediaId() {
        return sourceMediaId;
    }

    public void setSourceMediaId(String sourceMediaId) {
        this.sourceMediaId = sourceMediaId;
    }

    public String getSourceMediaType() {
        return sourceMediaType;
    }

    public void setSourceMediaType(String sourceMediaType) {
        this.sourceMediaType = sourceMediaType;
    }

    public String getSourcePgcId() {
        return sourcePgcId;
    }

    public void setSourcePgcId(String sourcePgcId) {
        this.sourcePgcId = sourcePgcId;
    }

    public String getSourceMediaName() {
        return sourceMediaName;
    }

    public void setSourceMediaName(String sourceMediaName) {
        this.sourceMediaName = sourceMediaName;
    }

    public String getSourceMediaIcon() {
        return sourceMediaIcon;
    }

    public void setSourceMediaIcon(String sourceMediaIcon) {
        this.sourceMediaIcon = sourceMediaIcon;
    }
}
