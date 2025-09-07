package com.lcworld.haiwainet.ui.mine.bean;

import com.lcworld.haiwainet.ui.home.bean.OriginBean;

import java.io.Serializable;

/**
 * 描述 新鲜事news
 */

public class TopicsNewsBean implements Serializable {
    /**
     * "id": 72212320352342016,
     * "siteId": 1,
     * "status": 1,
     * "createTime": 1528465601000,
     * "lastModifyTime": 1528465609000,
     * "contentId": "72212320352342016",
     * "auditStatus": 1,
     * "title": "60秒！最新的上海城市形象片来啦，先睹为快吧！",
     * "shortTitle": "60秒！最新的上海城市形象片来啦，先睹为快吧！",
     * "summary": "60秒！最新的上海城市形象片来啦，先睹为快吧！",
     * "outLink": "",
     * "typeId": null,
     * "contenttypeId": 2,
     * "thumbUrl": "http://192.168.12.100/api-file/img/20180608/b848137e-246b-408a-931c-fa09df310e99.jpeg",
     * "thumbIds": "72204749633622016",
     * "longitude": 121.4828,
     * "latitude": 31.2389,
     * "verticalPictureUrl": null,
     * "location": "上海市",
     * "releaseTime": 1528465609000,
     * "linkUrl": "http://api.haiwainet.cn/api-cms/pshare/28254470756540416/content_72212320352342016_0.html",
     * "attachmentIds": null,
     * "hiddenMap": 1,
     * "keywordIds": "上海 形象",
     * "originUrl": null,
     * "originId": null,
     * "origin": null,
     * "author": "陈亚楠",
     * "atlasContent": null,
     * "snsTopicId": null,
     * "attachmentUrls": null,
     * "vedioUrl": null,
     * "videoLength": null,
     * "collectionFlag": false,
     * "followFlag": false,
     * "topicCounts": 0,
     * "newsPostCounts": 0,
     * "newsFollowCounts": 0,
     * "newsCollectCounts": 1,
     * "newPostFollowCounts": null,
     * "snsOrginId": null,
     * "incidentTime": null,
     * "eventId": null,
     * "distance1": 85.53,
     * "thumbUrlList": null,
     * "thumbUrlsLength": null,
     * "content": null,
     * "editor": "admin",
     * "userId": null,
     * "memberId": null
     */

    private String id;
    private String siteId;
    private String status;
    private String createTime;
    private String lastModifyTime;
    private String contentId;
    private String auditStatus;
    private String title;
    private String shortTitle;
    private String summary;
    private String outLink;
    private String typeId;
    private String contenttypeId;
    private String thumbUrl;
    private String thumbIds;
    private String longitude;
    private String latitude;
    private String verticalPictureUrl;
    private String location;
    private String releaseTime;
    private String linkUrl;
    private String attachmentIds;
    private String keywordIds;
    private String originUrl;
    private String originId;
    private OriginBean origin;  //新闻来源
    private String author;
    private String atlasContent;
    private String snsTopicId;
    private String attachmentUrls;
    private String vedioUrl;
    private String videoLength;
    private String collectionFlag;
    private String followFlag;
    private Integer topicCounts;
    private String newsPostCounts;
    private String newsFollowCounts;
    private String newsCollectCounts;
    private String newPostFollowCounts;
    private String snsOrginId;
    private String incidentTime;
    private String eventId;
    private String distance1;
    private String thumbUrlList;
    private String thumbUrlsLength;
    private String content;
    private String editor;
    private String userId;
    private String memberId;
    private int hiddenMap;

    public Integer getTopicCounts() {
        return topicCounts;
    }

    public void setTopicCounts(Integer topicCounts) {
        this.topicCounts = topicCounts;
    }

    public int getHiddenMap() {
        return hiddenMap;
    }

    public void setHiddenMap(int hiddenMap) {
        this.hiddenMap = hiddenMap;
    }
    public OriginBean getOrigin() {
        return origin;
    }

    public void setOrigin(OriginBean origin) {
        this.origin = origin;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSiteId() {
        return siteId;
    }

    public void setSiteId(String siteId) {
        this.siteId = siteId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getLastModifyTime() {
        return lastModifyTime;
    }

    public void setLastModifyTime(String lastModifyTime) {
        this.lastModifyTime = lastModifyTime;
    }

    public String getContentId() {
        return contentId;
    }

    public void setContentId(String contentId) {
        this.contentId = contentId;
    }

    public String getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(String auditStatus) {
        this.auditStatus = auditStatus;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getShortTitle() {
        return shortTitle;
    }

    public void setShortTitle(String shortTitle) {
        this.shortTitle = shortTitle;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getOutLink() {
        return outLink;
    }

    public void setOutLink(String outLink) {
        this.outLink = outLink;
    }

    public String getTypeId() {
        return typeId;
    }

    public void setTypeId(String typeId) {
        this.typeId = typeId;
    }

    public String getContenttypeId() {
        return contenttypeId;
    }

    public void setContenttypeId(String contenttypeId) {
        this.contenttypeId = contenttypeId;
    }

    public String getThumbUrl() {
        return thumbUrl;
    }

    public void setThumbUrl(String thumbUrl) {
        this.thumbUrl = thumbUrl;
    }

    public String getThumbIds() {
        return thumbIds;
    }

    public void setThumbIds(String thumbIds) {
        this.thumbIds = thumbIds;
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

    public String getVerticalPictureUrl() {
        return verticalPictureUrl;
    }

    public void setVerticalPictureUrl(String verticalPictureUrl) {
        this.verticalPictureUrl = verticalPictureUrl;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getReleaseTime() {
        return releaseTime;
    }

    public void setReleaseTime(String releaseTime) {
        this.releaseTime = releaseTime;
    }

    public String getLinkUrl() {
        return linkUrl;
    }

    public void setLinkUrl(String linkUrl) {
        this.linkUrl = linkUrl;
    }

    public String getAttachmentIds() {
        return attachmentIds;
    }

    public void setAttachmentIds(String attachmentIds) {
        this.attachmentIds = attachmentIds;
    }

    public String getKeywordIds() {
        return keywordIds;
    }

    public void setKeywordIds(String keywordIds) {
        this.keywordIds = keywordIds;
    }

    public String getOriginUrl() {
        return originUrl;
    }

    public void setOriginUrl(String originUrl) {
        this.originUrl = originUrl;
    }

    public String getOriginId() {
        return originId;
    }

    public void setOriginId(String originId) {
        this.originId = originId;
    }

//    public String getOrigin() {
//        return origin;
//    }
//
//    public void setOrigin(String origin) {
//        this.origin = origin;
//    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getAtlasContent() {
        return atlasContent;
    }

    public void setAtlasContent(String atlasContent) {
        this.atlasContent = atlasContent;
    }

    public String getSnsTopicId() {
        return snsTopicId;
    }

    public void setSnsTopicId(String snsTopicId) {
        this.snsTopicId = snsTopicId;
    }

    public String getAttachmentUrls() {
        return attachmentUrls;
    }

    public void setAttachmentUrls(String attachmentUrls) {
        this.attachmentUrls = attachmentUrls;
    }

    public String getVedioUrl() {
        return vedioUrl;
    }

    public void setVedioUrl(String vedioUrl) {
        this.vedioUrl = vedioUrl;
    }

    public String getVideoLength() {
        return videoLength;
    }

    public void setVideoLength(String videoLength) {
        this.videoLength = videoLength;
    }

    public String getCollectionFlag() {
        return collectionFlag;
    }

    public void setCollectionFlag(String collectionFlag) {
        this.collectionFlag = collectionFlag;
    }

    public String getFollowFlag() {
        return followFlag;
    }

    public void setFollowFlag(String followFlag) {
        this.followFlag = followFlag;
    }

    public String getNewsPostCounts() {
        return newsPostCounts;
    }

    public void setNewsPostCounts(String newsPostCounts) {
        this.newsPostCounts = newsPostCounts;
    }

    public String getNewsFollowCounts() {
        return newsFollowCounts;
    }

    public void setNewsFollowCounts(String newsFollowCounts) {
        this.newsFollowCounts = newsFollowCounts;
    }

    public String getNewsCollectCounts() {
        return newsCollectCounts;
    }

    public void setNewsCollectCounts(String newsCollectCounts) {
        this.newsCollectCounts = newsCollectCounts;
    }

    public String getNewPostFollowCounts() {
        return newPostFollowCounts;
    }

    public void setNewPostFollowCounts(String newPostFollowCounts) {
        this.newPostFollowCounts = newPostFollowCounts;
    }

    public String getSnsOrginId() {
        return snsOrginId;
    }

    public void setSnsOrginId(String snsOrginId) {
        this.snsOrginId = snsOrginId;
    }

    public String getIncidentTime() {
        return incidentTime;
    }

    public void setIncidentTime(String incidentTime) {
        this.incidentTime = incidentTime;
    }

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getDistance1() {
        return distance1;
    }

    public void setDistance1(String distance1) {
        this.distance1 = distance1;
    }

    public String getThumbUrlList() {
        return thumbUrlList;
    }

    public void setThumbUrlList(String thumbUrlList) {
        this.thumbUrlList = thumbUrlList;
    }

    public String getThumbUrlsLength() {
        return thumbUrlsLength;
    }

    public void setThumbUrlsLength(String thumbUrlsLength) {
        this.thumbUrlsLength = thumbUrlsLength;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getEditor() {
        return editor;
    }

    public void setEditor(String editor) {
        this.editor = editor;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    @Override
    public int hashCode() {
        return 1;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof TopicsNewsBean)) {
            return false;
        } else {
            return this.memberId.equals(((TopicsNewsBean) obj).memberId);
        }

    }
}
