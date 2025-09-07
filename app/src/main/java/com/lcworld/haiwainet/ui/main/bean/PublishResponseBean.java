package com.lcworld.haiwainet.ui.main.bean;

import com.lcworld.haiwainet.ui.nearby.bean.TopicsBean;

import java.io.Serializable;
import java.util.List;

/**
 * 作者 Wang
 * 日期 2017/11/16.
 * 描述
 */

public class PublishResponseBean implements Serializable {

    private String id;//":"259524915072602112",
    private String productCode;//":"PRD001",
    private String freshType;//":0,
    private String contentType;//":"CT007",
    private String sourceType;//":"SUT03",
    private String mediaId;//":null,
    private String pgcId;//":137439,
    private String mediaType;//":"pgc",
    private String mediaName;//":null,
    private String mediaGender;//":null,
    private String mediaIcon;//":null,
    private String mediaSignature;//":null,

    private String circleId;//":null,
    private String circleName;//":null,
    private String circleCover;//":null,
    private String relatedType;//":null,
    private String relatedId;//":null,
    private String relatedTitle;//":null,
    private String relatedCover;//":null,
    private String commentNum;//":0,
    private String anonymous;//":null,
    private String longitude;//":null,
    private String latitude;//":null,
    private String countryCode;//":null,
    private String country;//":null,
    private String upNum;//":0,


    private String content;//":"<span data_id='533' data_type='topic'>又到一年开学季</span>",
    private String province;//":null,
    private String city;//":null,
    private String address;//":null,
    private String priority;//":null,
    private String shareUrl;//":null,
    private String isAdminSet;//":null,
    private String auditor;//":null,
    private String auditMsg;//":null,
    private String auditStatus;//":"AUDIT-00",
    private String status;//":"2",

    private String releaseTime;//":null,
    private String createTime;//":1573124403809,
    private String updateTime;//":1573124403809,
    private String timingTime;//":null,
    private List<String> fileList;
    private List<TopicsBean> topicList;

    public List<TopicsBean> getTopicList() {
        return topicList;
    }

    public void setTopicList(List<TopicsBean> topicList) {
        this.topicList = topicList;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getFreshType() {
        return freshType;
    }

    public void setFreshType(String freshType) {
        this.freshType = freshType;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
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

    public String getMediaName() {
        return mediaName;
    }

    public void setMediaName(String mediaName) {
        this.mediaName = mediaName;
    }

    public String getMediaGender() {
        return mediaGender;
    }

    public void setMediaGender(String mediaGender) {
        this.mediaGender = mediaGender;
    }

    public String getMediaIcon() {
        return mediaIcon;
    }

    public void setMediaIcon(String mediaIcon) {
        this.mediaIcon = mediaIcon;
    }

    public String getMediaSignature() {
        return mediaSignature;
    }

    public void setMediaSignature(String mediaSignature) {
        this.mediaSignature = mediaSignature;
    }

    public String getCircleId() {
        return circleId;
    }

    public void setCircleId(String circleId) {
        this.circleId = circleId;
    }

    public String getCircleName() {
        return circleName;
    }

    public void setCircleName(String circleName) {
        this.circleName = circleName;
    }

    public String getCircleCover() {
        return circleCover;
    }

    public void setCircleCover(String circleCover) {
        this.circleCover = circleCover;
    }

    public String getRelatedType() {
        return relatedType;
    }

    public void setRelatedType(String relatedType) {
        this.relatedType = relatedType;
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

    public String getRelatedCover() {
        return relatedCover;
    }

    public void setRelatedCover(String relatedCover) {
        this.relatedCover = relatedCover;
    }

    public String getCommentNum() {
        return commentNum;
    }

    public void setCommentNum(String commentNum) {
        this.commentNum = commentNum;
    }

    public String getAnonymous() {
        return anonymous;
    }

    public void setAnonymous(String anonymous) {
        this.anonymous = anonymous;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getUpNum() {
        return upNum;
    }

    public void setUpNum(String upNum) {
        this.upNum = upNum;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getShareUrl() {
        return shareUrl;
    }

    public void setShareUrl(String shareUrl) {
        this.shareUrl = shareUrl;
    }

    public String getIsAdminSet() {
        return isAdminSet;
    }

    public void setIsAdminSet(String isAdminSet) {
        this.isAdminSet = isAdminSet;
    }

    public String getAuditor() {
        return auditor;
    }

    public void setAuditor(String auditor) {
        this.auditor = auditor;
    }

    public String getAuditMsg() {
        return auditMsg;
    }

    public void setAuditMsg(String auditMsg) {
        this.auditMsg = auditMsg;
    }

    public String getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(String auditStatus) {
        this.auditStatus = auditStatus;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReleaseTime() {
        return releaseTime;
    }

    public void setReleaseTime(String releaseTime) {
        this.releaseTime = releaseTime;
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

    public String getTimingTime() {
        return timingTime;
    }

    public void setTimingTime(String timingTime) {
        this.timingTime = timingTime;
    }

    public List<String> getFileList() {
        return fileList;
    }

    public void setFileList(List<String> fileList) {
        this.fileList = fileList;
    }
}
