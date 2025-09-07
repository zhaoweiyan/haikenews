package com.lcworld.haiwainet.cache.bean;

import com.lcworld.haiwainet.ui.attention.bean.CommentBean;
import com.lcworld.haiwainet.ui.home.bean.AtlasBean;
import com.lcworld.haiwainet.ui.home.bean.EventContent;
import com.lcworld.haiwainet.ui.home.bean.FileInfoBean;
import com.lcworld.haiwainet.ui.home.bean.OriginBean;
import com.lcworld.haiwainet.ui.nearby.bean.TopicsBean;
import com.lcworld.haiwainet.ui.nearby.bean.TrajectoryData;

import java.io.Serializable;
import java.util.List;

/**
 * 作者 Wang
 * 日期 2017/11/22.
 * 描述 新闻实体类
 */

public class NewsBean implements Serializable {

    private int duration;
    private String endLocation;
    private String startLocation;
    private long endTime;
    private long startTime;
    private long eventId;
    private String thumbUrls;
    private String trackPathUrl;

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getEndLocation() {
        return endLocation;
    }

    public void setEndLocation(String endLocation) {
        this.endLocation = endLocation;
    }

    public String getStartLocation() {
        return startLocation;
    }

    public void setStartLocation(String startLocation) {
        this.startLocation = startLocation;
    }

    public long getEndTime() {
        return endTime;
    }

    public void setEndTime(long endTime) {
        this.endTime = endTime;
    }

    public long getStartTime() {
        return startTime;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public long getEventId() {
        return eventId;
    }

    public void setEventId(long eventId) {
        this.eventId = eventId;
    }

    public String getThumbUrls() {
        return thumbUrls;
    }

    public void setThumbUrls(String thumbUrls) {
        this.thumbUrls = thumbUrls;
    }

    public String getTrackPathUrl() {
        return trackPathUrl;
    }

    public void setTrackPathUrl(String trackPathUrl) {
        this.trackPathUrl = trackPathUrl;
    }

    private String specialId;
    private String parentId;
    private String specialName;
    private String keywords;
    private String logo;
    private String creator;
    private String sortNum;
    private String categoryIds;
    private String specialUrl;
    private String logoUrl;
    private List<NewsBean> cmsContentVoList;
    private TrajectoryData trajectoryData;

    public TrajectoryData getTrajectoryData() {
        return trajectoryData;
    }

    public void setTrajectoryData(TrajectoryData trajectoryData) {
        this.trajectoryData = trajectoryData;
    }

    public String getSpecialId() {
        return specialId;
    }

    public void setSpecialId(String specialId) {
        this.specialId = specialId;
    }

    public String getParentId() {
        return parentId;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    public void setIncidentTime(long incidentTime) {
        this.incidentTime = incidentTime;
    }

    public String getSpecialName() {
        return specialName;
    }

    public void setSpecialName(String specialName) {
        this.specialName = specialName;
    }

    public String getKeywords() {
        return keywords;
    }

    public void setKeywords(String keywords) {
        this.keywords = keywords;
    }

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public String getCreator() {
        return creator;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public String getSortNum() {
        return sortNum;
    }

    public void setSortNum(String sortNum) {
        this.sortNum = sortNum;
    }

    public String getCategoryIds() {
        return categoryIds;
    }

    public void setCategoryIds(String categoryIds) {
        this.categoryIds = categoryIds;
    }

    public String getSpecialUrl() {
        return specialUrl;
    }

    public void setSpecialUrl(String specialUrl) {
        this.specialUrl = specialUrl;
    }

    public String getLogoUrl() {
        return logoUrl;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }

    public List<NewsBean> getCmsContentVoList() {
        return cmsContentVoList;
    }

    public void setCmsContentVoList(List<NewsBean> cmsContentVoList) {
        this.cmsContentVoList = cmsContentVoList;
    }

    private int topicType;

    public long getIncidentTime() {
        return incidentTime;
    }

    public void setIncidenTtime(long incidentTime) {
        this.incidentTime = incidentTime;
    }

    private long incidentTime;

    public int getTopicType() {
        return topicType;
    }

    public void setTopicType(int topicType) {
        this.topicType = topicType;
    }

    private String anonymous;

    public String getAnonymous() {
        return anonymous;
    }

    public void setAnonymous(String anonymous) {
        this.anonymous = anonymous;
    }

    private String nickName;

    public String getNickName() {
        return nickName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    private String url;

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    private String address;

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    private double distance;

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public double getDistance1() {
        return distance1;
    }

    public void setDistance1(double distance1) {
        this.distance1 = distance1;
    }

    private double distance1;
    private String vedioUrl;

    public String getVedioUrl() {
        return vedioUrl;
    }

    public void setVedioUrl(String vedioUrl) {
        this.vedioUrl = vedioUrl;
    }

    private String commentNum;
    private String upNum;
    private String memberId;
    private String topicId;
    private String up;
    private String concernType;
    private String summary;
    private EventContent eventContent;

    public EventContent getEventContent() {
        return eventContent;
    }

    public void setEventContent(EventContent eventContent) {
        this.eventContent = eventContent;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getUp() {
        return up;
    }

    public void setUp(String up) {
        this.up = up;
    }

    public String getConcernType() {
        return concernType;
    }

    public void setConcernType(String concernType) {
        this.concernType = concernType;
    }

    public String getCommentNum() {
        return commentNum;
    }

    public void setCommentNum(String commentNum) {
        this.commentNum = commentNum;
    }

    public String getUpNum() {
        return upNum;
    }

    public void setUpNum(String upNum) {
        this.upNum = upNum;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public String getTopicId() {
        return topicId;
    }

    public void setTopicId(String topicId) {
        this.topicId = topicId;
    }

    private String siteId;
    private String status;
    private long createTime;
    private long lastModifyTime;
    private String contentId;
    private String content;
    private String author;
    private String title;
    private String shortTitle;
    private String contenttypeId;  ////1普通  2图文  3焦点  4头条   5图集   6视频
    private String linkUrl;
    private String keywordIds;
    private String description;
    private Object editor;
    private long releaseTime;
    private String priority;
    private String attachmentIds;   //attachmentIds
    private String thumbUrl;   //图片地址
    private double longitude;
    private double latitude;
    private String top;
    private String releaseTimeStr;
    private String rangeNowTimeStr;
    private String location;
    private int topicCounts;
    private String auditStatus;
    private String categoryId;
    //    private String aboutNewIds;  //新版去掉了相关新闻！！！新版去掉了相关新闻！！！新版去掉了相关新闻！！！
    private int newsPostCounts;   //新闻评论数;
    private int newsFollowCounts;   //新闻点赞数;
    private String tagIds;    //新闻的标签，逗号分割
    private boolean collectionFlag;  //是否收藏过标识  	是否收藏 true为收藏
    private List<CommentBean> snsPostVoList;  //相关的评论
    private List<FileInfoBean> fileInfoList;   //相关的图片
    private List<NewsBean> cmsContentList;   //相关的新闻
    private List<TopicsBean> snsTopicList;    //相关的爆料
    private String avatar;
    private OriginBean origin;  //新闻来源
    private List<AtlasBean> atlasContent;
    private String outLink;
    private int hiddenMap;
    private boolean isWatch;//是否查看过该新闻

    public boolean isWatch() {
        return isWatch;
    }

    public void setWatch(boolean watch) {
        isWatch = watch;
    }

    public int getHiddenMap() {
        return hiddenMap;
    }

    public void setHiddenMap(int hiddenMap) {
        this.hiddenMap = hiddenMap;
    }

    public String getOutLink() {
        return outLink;
    }

    public void setOutLink(String outLink) {
        this.outLink = outLink;
    }

    public OriginBean getOrigin() {
        return origin;
    }

    public void setOrigin(OriginBean origin) {
        this.origin = origin;
    }


    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public List<TopicsBean> getSnsTopicList() {
        return snsTopicList;
    }

    public void setSnsTopicList(List<TopicsBean> snsTopicList) {
        this.snsTopicList = snsTopicList;
    }

    public int getNewsPostCounts() {
        return newsPostCounts;
    }

    public void setNewsPostCounts(int newsPostCounts) {
        this.newsPostCounts = newsPostCounts;
    }

    public int getNewsFollowCounts() {
        return newsFollowCounts;
    }

    public void setNewsFollowCounts(int newFollowCounts) {
        this.newsFollowCounts = newFollowCounts;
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

    public boolean isCollectionFlag() {
        return collectionFlag;
    }

    public void setCollectionFlag(boolean collectionFlag) {
        this.collectionFlag = collectionFlag;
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

    public long getCreateTime() {
        return createTime;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public long getLastModifyTime() {
        return lastModifyTime;
    }

    public void setLastModifyTime(long lastModifyTime) {
        this.lastModifyTime = lastModifyTime;
    }

    public String getContentId() {
        return contentId;
    }

    public void setContentId(String contentId) {
        this.contentId = contentId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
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

    public String getTagIds() {
        return tagIds;
    }

    public void setTagIds(String tagIds) {
        this.tagIds = tagIds;
    }

    public String getLinkUrl() {
        return linkUrl;
    }

    public void setLinkUrl(String linkUrl) {
        this.linkUrl = linkUrl;
    }

    public String getKeywordIds() {
        return keywordIds;
    }

    public void setKeywordIds(String keywordIds) {
        this.keywordIds = keywordIds;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Object getEditor() {
        return editor;
    }

    public void setEditor(Object editor) {
        this.editor = editor;
    }

    public long getReleaseTime() {
        return releaseTime;
    }

    public void setReleaseTime(long releaseTime) {
        this.releaseTime = releaseTime;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getAttachmentIds() {
        return attachmentIds;
    }

    public void setAttachmentIds(String attachmentIds) {
        this.attachmentIds = attachmentIds;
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

    public String getTop() {
        return top;
    }

    public void setTop(String top) {
        this.top = top;
    }

    public String getReleaseTimeStr() {
        return releaseTimeStr;
    }

    public void setReleaseTimeStr(String releaseTimeStr) {
        this.releaseTimeStr = releaseTimeStr;
    }

    public String getRangeNowTimeStr() {
        return rangeNowTimeStr;
    }

    public void setRangeNowTimeStr(String rangeNowTimeStr) {
        this.rangeNowTimeStr = rangeNowTimeStr;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getTopicCounts() {
        return topicCounts;
    }

    public void setTopicCounts(int topicCounts) {
        this.topicCounts = topicCounts;
    }

    public String getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(String auditStatus) {
        this.auditStatus = auditStatus;
    }

    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    public List<CommentBean> getSnsPostVoList() {
        return snsPostVoList;
    }

    public void setSnsPostVoList(List<CommentBean> snsPostVoList) {
        this.snsPostVoList = snsPostVoList;
    }

    public List<FileInfoBean> getFileInfoList() {
        return fileInfoList;
    }

    public void setFileInfoList(List<FileInfoBean> fileInfoList) {
        this.fileInfoList = fileInfoList;
    }

    public List<NewsBean> getCmsContentList() {
        return cmsContentList;
    }

    public void setCmsContentList(List<NewsBean> cmsContentList) {
        this.cmsContentList = cmsContentList;
    }

    public List<AtlasBean> getAtlasContent() {
        return atlasContent;
    }

    public void setAtlasContent(List<AtlasBean> atlasContent) {
        this.atlasContent = atlasContent;
    }


    private MoreDataBean moreData;

    public MoreDataBean getMoreData() {
        return moreData;
    }

    public void setMoreData(MoreDataBean moreData) {
        this.moreData = moreData;
    }

    public static class MoreDataBean {
        private NewsBean cmsContentData;

        public NewsBean getCmsContentData() {
            return cmsContentData;
        }

        public void setCmsContentData(NewsBean cmsContentData) {
            this.cmsContentData = cmsContentData;
        }
    }
}
