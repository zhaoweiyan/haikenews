package com.lcworld.haiwainet.framework.bean;

import java.util.List;

public class CommentRequestBean {

    private static CommentRequestBean commentRequestBean;

    private CommentRequestBean() {

    }

    /**
     * 不用单例，防止传参被复用
     * @return
     */
    public static CommentRequestBean getInstance() {
        commentRequestBean = new CommentRequestBean();
        return commentRequestBean;
    }

    private String contentType;//内容类型（CT001：图文，CT002：图集.....
    private String relatedId;//关联内容id
    private String relatedTitle;//关联内容标题
    private String relatedType;//关联类型
    private String relatedMediaId;//关联内容作者媒体号---统计用
    private String relatedMediaType;//关联内容作者媒体号类型---统计用
    private String relatedPgcId;//关联内容作者PGC媒体号---统计用
    private String relatedCover;//关联内容封面图
    private String content;//评论内容
    private String commentId;//评论id
    private String address;//评论位置
    private String parentId;//评论父id
    private double longitude;
    private double latitude;
    private String productCode;//产品编码（PRD001：海客新闻，PRD002：海客视频，PRD003：海客主站）
    private String sourceType;//来源（SUT01：编辑平台，SUT02：客户端，SUT03：创作者平台）
    private int isAuthor;//是否作者 0 否 1 是

    private List<String> channel_id;
    private String sensorType;
    private String content_tag;
    private String operationType;
    private String toMediaId;
    private String toPgcId;
    private String toMediaType;
    private String toMediaName;
    private String toMediaIcon;
    private String toMediaIsAuthor;
    private String toContent;

    // <<=================闪评增加的=======================================>>
    private String mediaId;//评论者id（ugc/sgc）
    private String pgcId;//评论者id（pgc）
    private String mediaType;//评论者用户类型：ugc/pgc/sgc
    private String flashCommentId;//闪评id
// <<=====================================================================>>

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public String getRelatedId() {
        return relatedId;
    }

    public void setRelatedId(String relatedId) {
        this.relatedId = relatedId;
    }

    public String getRelatedTitle() {
        return relatedTitle;
    }

    public void setRelatedTitle(String relatedTitle) {
        this.relatedTitle = relatedTitle;
    }

    public String getRelatedType() {
        return relatedType;
    }

    public void setRelatedType(String relatedType) {
        this.relatedType = relatedType;
    }

    public String getRelatedMediaId() {
        return relatedMediaId;
    }

    public void setRelatedMediaId(String relatedMediaId) {
        this.relatedMediaId = relatedMediaId;
    }

    public String getRelatedMediaType() {
        return relatedMediaType;
    }

    public void setRelatedMediaType(String relatedMediaType) {
        this.relatedMediaType = relatedMediaType;
    }

    public String getRelatedPgcId() {
        return relatedPgcId;
    }

    public void setRelatedPgcId(String relatedPgcId) {
        this.relatedPgcId = relatedPgcId;
    }

    public String getRelatedCover() {
        return relatedCover;
    }

    public void setRelatedCover(String relatedCover) {
        this.relatedCover = relatedCover;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getCommentId() {
        return commentId;
    }

    public void setCommentId(String commentId) {
        this.commentId = commentId;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getParentId() {
        return parentId;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public int getIsAuthor() {
        return isAuthor;
    }

    public void setIsAuthor(int isAuthor) {
        this.isAuthor = isAuthor;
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

    public String getToMediaName() {
        return toMediaName;
    }

    public void setToMediaName(String toMediaName) {
        this.toMediaName = toMediaName;
    }

    public String getToMediaIsAuthor() {
        return toMediaIsAuthor;
    }

    public void setToMediaIsAuthor(String toMediaIsAuthor) {
        this.toMediaIsAuthor = toMediaIsAuthor;
    }

    public String getToMediaIcon() {
        return toMediaIcon;
    }

    public void setToMediaIcon(String toMediaIcon) {
        this.toMediaIcon = toMediaIcon;
    }

    public String getToContent() {
        return toContent;
    }

    public void setToContent(String toContent) {
        this.toContent = toContent;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getSourceType() {
        return sourceType;
    }

    public void setSourceType(String sourceType) {
        this.sourceType = sourceType;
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

    public String getFlashCommentId() {
        return flashCommentId;
    }

    public void setFlashCommentId(String flashCommentId) {
        this.flashCommentId = flashCommentId;
    }
}
