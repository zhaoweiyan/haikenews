package com.lcworld.haiwainet.ui.mine.bean;

import com.lcworld.haiwainet.cache.bean.NewsBean;
import com.lcworld.haiwainet.ui.attention.bean.CommentBean;
import com.lcworld.haiwainet.ui.home.bean.SearchHaikeHaoBean;

/**
 * 作者 Wang
 * 日期 2017/12/8.
 * 描述 消息的实体类
 */

public class MessageBean {

    private String messageId;
    private int bevType;
    private int targetType;
    private int subjectType;
    private String isRead;
    private NewsBean subjectCmsContent; //新闻主体
    private DynamicBean subjectSnsTopic; //新鲜事主体
    private CommentBean snsPostOrigin; //被评论主体
    private CommentBean snsPostFromSender; //最终评论
    private SearchHaikeHaoBean memberMsgSender;

    public String getMessageId() {
        return messageId;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public int getBevType() {
        return bevType;
    }

    public void setBevType(int bevType) {
        this.bevType = bevType;
    }

    public int getTargetType() {
        return targetType;
    }

    public void setTargetType(int targetType) {
        this.targetType = targetType;
    }

    public int getSubjectType() {
        return subjectType;
    }

    public void setSubjectType(int subjectType) {
        this.subjectType = subjectType;
    }

    public String getIsRead() {
        return isRead;
    }

    public void setIsRead(String isRead) {
        this.isRead = isRead;
    }

    public NewsBean getSubjectCmsContent() {
        return subjectCmsContent;
    }

    public void setSubjectCmsContent(NewsBean subjectCmsContent) {
        this.subjectCmsContent = subjectCmsContent;
    }

    public DynamicBean getSubjectSnsTopic() {
        return subjectSnsTopic;
    }

    public void setSubjectSnsTopic(DynamicBean subjectSnsTopic) {
        this.subjectSnsTopic = subjectSnsTopic;
    }

    public CommentBean getSnsPostOrigin() {
        return snsPostOrigin;
    }

    public void setSnsPostOrigin(CommentBean snsPostOrigin) {
        this.snsPostOrigin = snsPostOrigin;
    }

    public CommentBean getSnsPostFromSender() {
        return snsPostFromSender;
    }

    public void setSnsPostFromSender(CommentBean snsPostFromSender) {
        this.snsPostFromSender = snsPostFromSender;
    }

    public SearchHaikeHaoBean getMemberMsgSender() {
        return memberMsgSender;
    }

    public void setMemberMsgSender(SearchHaikeHaoBean memberMsgSender) {
        this.memberMsgSender = memberMsgSender;
    }
}
