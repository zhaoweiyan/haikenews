package com.lcworld.haiwainet.ui.home.bean;

import com.google.gson.annotations.JsonAdapter;
import com.lcworld.haiwainet.framework.gson.IllegalJsonDeserializer;
import com.lcworld.haiwainet.ui.home.holder.ContentType;
import com.lcworld.haiwainet.ui.nearby.bean.TopicsBean;
import com.lcworld.haiwainet.ui.video.bean.CategoryBean;

import java.io.Serializable;
import java.util.List;

@JsonAdapter(IllegalJsonDeserializer.class)
public class NewsInfoBean implements Serializable,WrapContent {
    private String id;
    private String specialId;
    private String contentType;
    private String specialName;//专题的标题  weiyan20190306
    private String type;    //列表是两种contentType和type区分，详情是只有contentType区分       type 3组图 5视觉  其他是一个图三个图
    private String outLink;//(有外链打开外链，没外链，type是15跳转两会，不是15跳转新闻详情)
    private String title;//新闻标题
    private String articelTitle;
    private String showType;
    private String releaseTime;
    private String longitude;
    private String latitude;
    private String sourceName;
    private String sourceCode;
    private List<ImgBean> imgList;
    private String shoulderTitle;
    private String viceTitle;
    private String keyWord;
    private String location;
    private String careStatus;
    private String videoUrl;
    private String videoPlayCount;
    private String videoLength;
    private String imgClickCount;
    private String commentCount;
    private String likeCount;
    private boolean watch;
    private String mediaId;
    private OriginBean origin;
    private Integer sourceType = -1; ////来源 1系统 2 ugc 3 pgc 4 后台
    private String mediaIcon;
    private String publishTime;
    private TopicsBean lastFreshNews;
    private String exp_id;
    private String strategy_id;
    private String retrieve_id;
    private String log_id;
    private String sensorType;
    private String executiveEditor;
    private String userId;
    private String author;
    private List<String> channelId;
    private String countryCodeTwo;
    private String tags;
    private boolean special;
    private String haikeIcon;
    private String summary;
    private List<CategoryBean> category;

    private String isH5;  // 如果是1，那么表示是新专题的h5，如果是0，或者是这个字段不存在，就表示是老专题
    private String shareUrl;

    public int getItemType() {
        if (special && imgList != null && imgList.size() > 0) {
            if (imgList.size() > 1) {
                return ContentType.SPECIAL_IMG_MULTIPLE;
            } else {
                //还需要判断是大横图还是小图，这里先写死
                return ContentType.SPECIAL_IMG_SMALL;
            }
        }
        if (type != null) {
            switch (type) {
                case "3":
                    return ContentType.ATLAS;
                case "5":
                    return ContentType.VIDEO;
                default:
                    if (imgList != null && imgList.size() > 0) {
                        if (imgList.size() > 2) {
                            return ContentType.IMG3;
                        } else {
                            int type = imgList.get(0).getImgType();
                            return type == 2 ? ContentType.ATLAS : ContentType.IMG1;
                        }
                    }
                    break;
            }
        }
        return ContentType.COMMON;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public List<CategoryBean> getCategory() {
        return category;
    }

    public void setCategory(List<CategoryBean> category) {
        this.category = category;
    }

    public String getIsH5() {
        return isH5;
    }

    public void setIsH5(String isH5) {
        this.isH5 = isH5;
    }

    public String getShareUrl() {
        return shareUrl;
    }

    public void setShareUrl(String shareUrl) {
        this.shareUrl = shareUrl;
    }

    public String getHaikeIcon() {
        return haikeIcon;
    }

    public void setHaikeIcon(String haikeIcon) {
        this.haikeIcon = haikeIcon;
    }

    public boolean isSpecial() {
        return special;
    }

    public void setSpecial(boolean special) {
        this.special = special;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public String getTags() {
        return tags;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    public String getCountryCodeTwo() {
        return countryCodeTwo;
    }

    public void setCountryCodeTwo(String countryCodeTwo) {
        this.countryCodeTwo = countryCodeTwo;
    }

    public List<String> getChannelId() {
        return channelId;
    }

    public void setChannelId(List<String> channelId) {
        this.channelId = channelId;
    }


    public String getExecutiveEditor() {
        return executiveEditor;
    }

    public void setExecutiveEditor(String executiveEditor) {
        this.executiveEditor = executiveEditor;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getSensorType() {
        return sensorType;
    }

    public void setSensorType(String sensorType) {
        this.sensorType = sensorType;
    }

    public String getExp_id() {
        return exp_id;
    }

    public void setExp_id(String exp_id) {
        this.exp_id = exp_id;
    }

    public String getStrategy_id() {
        return strategy_id;
    }

    public void setStrategy_id(String strategy_id) {
        this.strategy_id = strategy_id;
    }

    public String getRetrieve_id() {
        return retrieve_id;
    }

    public void setRetrieve_id(String retrieve_id) {
        this.retrieve_id = retrieve_id;
    }

    public String getLog_id() {
        return log_id;
    }

    public void setLog_id(String log_id) {
        this.log_id = log_id;
    }


    public TopicsBean getLastFreshNews() {
        return lastFreshNews;
    }

    public void setLastFreshNews(TopicsBean lastFreshNews) {
        this.lastFreshNews = lastFreshNews;
    }

    public String getArticelTitle() {
        return articelTitle;
    }

    public void setArticelTitle(String articelTitle) {
        this.articelTitle = articelTitle;
    }

    public String getOutLink() {
        return outLink;
    }

    public void setOutLink(String outLink) {
        this.outLink = outLink;
    }

    public String getPublishTime() {
        return publishTime;
    }

    public void setPublishTime(String publishTime) {
        this.publishTime = publishTime;
    }

    public String getMediaIcon() {
        return mediaIcon;
    }

    public void setMediaIcon(String mediaIcon) {
        this.mediaIcon = mediaIcon;
    }

    public Integer getSourceType() {
        return sourceType;
    }

    public void setSourceType(Integer sourceType) {
        this.sourceType = sourceType;
    }

    public OriginBean getOrigin() {
        return origin;
    }

    public void setOrigin(OriginBean origin) {
        this.origin = origin;
    }

    public String getMediaId() {
        return mediaId;
    }

    public void setMediaId(String mediaId) {
        this.mediaId = mediaId;
    }

    public String getCollectionId() {
        return collectionId;
    }

    public void setCollectionId(String collectionId) {
        this.collectionId = collectionId;
    }

    private String collectionId;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSpecialId() {
        return specialId;
    }

    public void setSpecialId(String specialId) {
        this.specialId = specialId;
    }

    public String getSpecialName() {
        return specialName;
    }

    public void setSpecialName(String specialName) {
        this.specialName = specialName;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setPriority(int priority) {
    }

    public String getShowType() {
        return showType;
    }

    public void setShowType(String showType) {
        this.showType = showType;
    }

    public String getReleaseTime() {
        return releaseTime;
    }

    public void setReleaseTime(String releaseTime) {
        this.releaseTime = releaseTime;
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

    public String getSourceName() {
        return sourceName;
    }

    public void setSourceName(String sourceName) {
        this.sourceName = sourceName;
    }

    public String getSourceCode() {
        return sourceCode;
    }

    public void setSourceCode(String sourceCode) {
        this.sourceCode = sourceCode;
    }

    public List<ImgBean> getImgList() {
        return imgList;
    }

    public void setImgList(List<ImgBean> imgList) {
        this.imgList = imgList;
    }

    public String getShoulderTitle() {
        return shoulderTitle;
    }

    public void setShoulderTitle(String shoulderTitle) {
        this.shoulderTitle = shoulderTitle;
    }

    public String getViceTitle() {
        return viceTitle;
    }

    public void setViceTitle(String viceTitle) {
        this.viceTitle = viceTitle;
    }

    public String getKeyWord() {
        return keyWord;
    }

    public void setKeyWord(String keyWord) {
        this.keyWord = keyWord;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getCareStatus() {
        return careStatus;
    }

    public void setCareStatus(String careStatus) {
        this.careStatus = careStatus;
    }

    public String getVideoUrl() {
        return videoUrl;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }

    public String getVideoPlayCount() {
        return videoPlayCount;
    }

    public void setVideoPlayCount(String videoPlayCount) {
        this.videoPlayCount = videoPlayCount;
    }

    public String getVideoLength() {
        return videoLength;
    }

    public void setVideoLength(String videoLength) {
        this.videoLength = videoLength;
    }

    public String getImgClickCount() {
        return imgClickCount;
    }

    public void setImgClickCount(String imgClickCount) {
        this.imgClickCount = imgClickCount;
    }

    public String getCommentCount() {
        return commentCount;
    }

    public void setCommentCount(String commentCount) {
        this.commentCount = commentCount;
    }

    public String getLikeCount() {
        return likeCount;
    }

    public void setLikeCount(String likeCount) {
        this.likeCount = likeCount;
    }

    public boolean isWatch() {
        return watch;
    }

    public void setWatch(boolean watch) {
        this.watch = watch;
    }

    public List<String> getChannel() {
        return channelId;
    }

    public void setChannel(List<String> channel) {
        this.channelId = channel;
    }
}
