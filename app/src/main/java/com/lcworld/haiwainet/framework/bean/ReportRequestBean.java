package com.lcworld.haiwainet.framework.bean;

import java.util.List;

public class ReportRequestBean {
    private static ReportRequestBean reportRequestBean;

    private ReportRequestBean() {

    }

    public static ReportRequestBean getInstance() {
//        不能用单例模式，容易出现之前放进来的数据未清空的情况
//        if (reportRequestBean == null) {
            reportRequestBean = new ReportRequestBean();
//        }
        return reportRequestBean;
    }

    /**
     * 单独加个字段，用来区分是否是广告的举报
     * 为advert则使用广告系统的接口，无值则还是使用之前的接口
     */
    private String materialType;
    /**
     * 点赞
     * 点赞评论不再关心是哪个文章的，详见海客新闻6.0文档内截图
     * @return
     */

    /**
     * 内容类型（CT001：图文，CT002：图集，CT003：视频，CT004：外链，CT005：专题，CT006：话题，CT007：新鲜事，CT008：小视频，CT009：活动，CT010：评论，CT011：事件，CT012：商品）
     */
    private String contentType;//,
    private String contentId;//,
    private String reportedMediaId;//,
    private String reportedMediaType;//,
    private String reportedPgcId;//
    private String reportReason;//

    /**
     * 神策统计
     */
    private List<String> channel_id;
    private String sensorType;
    private String content_tag;
    private String operationType;

    public static ReportRequestBean getReportRequestBean() {
        return reportRequestBean;
    }

    public static void setReportRequestBean(ReportRequestBean reportRequestBean) {
        ReportRequestBean.reportRequestBean = reportRequestBean;
    }

    public String getMaterialType() {
        return materialType;
    }

    public void setMaterialType(String materialType) {
        this.materialType = materialType;
    }

    public String getReportReason() {
        return reportReason;
    }

    public void setReportReason(String reportReason) {
        this.reportReason = reportReason;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public String getContentId() {
        return contentId;
    }

    public void setContentId(String contentId) {
        this.contentId = contentId;
    }

    public String getReportedMediaId() {
        return reportedMediaId;
    }

    public void setReportedMediaId(String reportedMediaId) {
        this.reportedMediaId = reportedMediaId;
    }

    public String getReportedMediaType() {
        return reportedMediaType;
    }

    public void setReportedMediaType(String reportedMediaType) {
        this.reportedMediaType = reportedMediaType;
    }

    public String getReportedPgcId() {
        return reportedPgcId;
    }

    public void setReportedPgcId(String reportedPgcId) {
        this.reportedPgcId = reportedPgcId;
    }

    public List<String> getChannel_id() {
        return channel_id;
    }

    public void setChannel_id(List<String> channel_id) {
        this.channel_id = channel_id;
    }

    public String getSensorType() {
        return sensorType;
    }

    public void setSensorType(String sensorType) {
        this.sensorType = sensorType;
    }

    public String getContent_tag() {
        return content_tag;
    }

    public void setContent_tag(String content_tag) {
        this.content_tag = content_tag;
    }

    public String getOperationType() {
        return operationType;
    }

    public void setOperationType(String operationType) {
        this.operationType = operationType;
    }
}
