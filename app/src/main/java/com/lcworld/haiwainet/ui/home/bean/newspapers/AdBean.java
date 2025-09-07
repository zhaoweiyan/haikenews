package com.lcworld.haiwainet.ui.home.bean.newspapers;

import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.home.holder.ContentDetailsType;

import java.util.List;

public class AdBean implements WrapContent {

    /**
     * 广告id，是这个广告的id，和当前广告内容的id即fileCode不是一回事
     * 广告id和广告内容id的区别
     */
    private String id;
    /**
     * 标签名称,tagName是什么，标签显示什么，广告、推广等 或者不显示
     */
    private String tagName;
    /**
     * 订单id  用来举报接口
     */
    private long orderId;
    /**
     * 物料id，用来不感兴趣接口
     */
    private int materialId;
    /**
     * 内容id使用的是这个，跳转时也用它，id和contentCode只是用到了统计的时候
     */
    private String fileCode;
    /**
     * 内容id。和 fileCode 应该是一致 的
     */

    private String contentCode;

    private String accessUrl;
    /**
     * 有且是1的时候跳外置浏览器
     */
    private String openType;
    private String title;
    /**
     * 圈子简介
     */
    private String brief;
    /**
     * 喜欢数
     */
    private String likeCount;
    /**
     * 广告位的摘要--横滑的那里展示的是广告的摘要
     */
    private String advertText;
    private String horizontal;
    private String vertical;
    private long publishTime=0l;
    private String materialType;
    private String contentType;
    private String overTime;

    private List<HotChannelBean> channelList;
    private String isH5;
    private String duration;
    private String collectType;
    private String templateType;
    private String mediaName;
    private String  mediaId;
    private String  pgcId;
    private float  ratio;
    private String  mediaType;
    /**
     * 开屏视频使用videourl，不用video这个字段
     */
    private String videoUrl;
    private String videoLength;
    private String viewCount;

    private String participateNum;//圈子/话题参与数


    /**
     * 以下四个时间是关于广告的，由AdvertBean映射而来
     *
     * 开始日期
     */
    private String startDate;
    /**
     * 结束日期
     */
    private String endDate;
    /**
     * 开始小时
     */
    private String startHour;
    /**
     * 结束小时
     */
    private String endHour;

    public String getTagName() {
        return tagName;
    }

    public void setTagName(String tagName) {
        this.tagName = tagName;
    }

    public long getOrderId() {
        return orderId;
    }

    public void setOrderId(long orderId) {
        this.orderId = orderId;
    }

    public int getMaterialId() {
        return materialId;
    }

    public void setMaterialId(int materialId) {
        this.materialId = materialId;
    }

    public String getBrief() {
        return brief;
    }

    public void setBrief(String brief) {
        this.brief = brief;
    }

    public String getLikeCount() {
        return likeCount;
    }

    public void setLikeCount(String likeCount) {
        this.likeCount = likeCount;
    }

    public float getRatio() {
        return ratio;
    }

    public void setRatio(float ratio) {
        this.ratio = ratio;
    }

    public String getOpenType() {
        return openType;
    }

    public void setOpenType(String openType) {
        this.openType = openType;
    }

    public String getViewCount() {
        return viewCount;
    }

    public void setViewCount(String viewCount) {
        this.viewCount = viewCount;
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

    public String getVideoLength() {
        return videoLength;
    }

    public void setVideoLength(String videoLength) {
        this.videoLength = videoLength;
    }

    public String getParticipateNum() {
        return participateNum;
    }

    public void setParticipateNum(String participateNum) {
        this.participateNum = participateNum;
    }

    public String getMediaName() {
        return mediaName;
    }

    public void setMediaName(String mediaName) {
        this.mediaName = mediaName;
    }

    public String getTemplateType() {
        return templateType;
    }

    public void setTemplateType(String templateType) {
        this.templateType = templateType;
    }

    public String getCollectType() {
        return collectType;
    }

    public void setCollectType(String collectType) {
        this.collectType = collectType;
    }

    public String getVideoUrl() {
        return videoUrl;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }

    /**
     * 内容详情类型
     *
     * @return
     */
    public int getContentDetailsType() {
        switch (StringUtil.setStrText(contentType)) {
            case "CT001"://图文
                return ContentDetailsType.NEWS;
            case "CT002"://图集
                return ContentDetailsType.ATLAS;
            case "CT003"://视频
                return ContentDetailsType.VIDEO;
            case "CT007"://新鲜事
                return ContentDetailsType.UGC;
            case "CT008"://小视频
                return ContentDetailsType.SMALL_VIDEO;
            case "CT005"://专题
                return ContentDetailsType.SPECIAL;
            case "CT015"://圈子
                return ContentDetailsType.CIRCLE;
            case "CT006"://话题
                return ContentDetailsType.TOPIC;
            case "CT004"://外链  默认跳转外链--倪工-威岩
                return ContentDetailsType.OUT_LINK;
            case "CT014"://投票
                return ContentDetailsType.VOTE;
            case "CT017"://
                return ContentDetailsType.LIVE;
            default://可能为空值，空值默认不跳转
                return ContentDetailsType.NULL;
        }
    }

    public String getIsH5() {
        return isH5;
    }

    public void setIsH5(String isH5) {
        this.isH5 = isH5;
    }

    public List<HotChannelBean> getChannelList() {
        return channelList;
    }

    public void setChannelList(List<HotChannelBean> channelList) {
        this.channelList = channelList;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFileCode() {
        return fileCode;
    }

    public void setFileCode(String fileCode) {
        this.fileCode = fileCode;
    }

    public String getAccessUrl() {
        return accessUrl;
    }

    public void setAccessUrl(String accessUrl) {
        this.accessUrl = accessUrl;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAdvertText() {
        return advertText;
    }

    public void setAdvertText(String advertText) {
        this.advertText = advertText;
    }

    public String getHorizontal() {
        return horizontal;
    }

    public void setHorizontal(String horizontal) {
        this.horizontal = horizontal;
    }

    public String getVertical() {
        return vertical;
    }

    public void setVertical(String vertical) {
        this.vertical = vertical;
    }




    public long getPublishTime() {
        return publishTime;
    }

    public void setPublishTime(long publishTime) {
        this.publishTime = publishTime;
    }



    public String getMaterialType() {
        return materialType;
    }

    public void setMaterialType(String materialType) {
        this.materialType = materialType;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public String getOverTime() {
        return overTime;
    }

    public void setOverTime(String overTime) {
        this.overTime = overTime;
    }

    public String getContentCode() {
        return contentCode;
    }

    public void setContentCode(String contentCode) {
        this.contentCode = contentCode;
    }



    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getStartHour() {
        return startHour;
    }

    public void setStartHour(String startHour) {
        this.startHour = startHour;
    }

    public String getEndHour() {
        return endHour;
    }

    public void setEndHour(String endHour) {
        this.endHour = endHour;
    }

    @Override
    public String toString() {
        return "AdBean{" +
                "id='" + id + '\'' +
                ", fileCode='" + fileCode + '\'' +
                ", contentCode='" + contentCode + '\'' +
                ", accessUrl='" + accessUrl + '\'' +
                ", openType='" + openType + '\'' +
                ", title='" + title + '\'' +
                ", brief='" + brief + '\'' +
                ", likeCount='" + likeCount + '\'' +
                ", advertText='" + advertText + '\'' +
                ", horizontal='" + horizontal + '\'' +
                ", vertical='" + vertical + '\'' +
                ", publishTime=" + publishTime +
                ", materialType='" + materialType + '\'' +
                ", contentType='" + contentType + '\'' +
                ", overTime='" + overTime + '\'' +
                ", channelList=" + channelList +
                ", isH5='" + isH5 + '\'' +
                ", duration='" + duration + '\'' +
                ", collectType='" + collectType + '\'' +
                ", templateType='" + templateType + '\'' +
                ", mediaName='" + mediaName + '\'' +
                ", mediaId='" + mediaId + '\'' +
                ", pgcId='" + pgcId + '\'' +
                ", ratio=" + ratio +
                ", mediaType='" + mediaType + '\'' +
                ", videoUrl='" + videoUrl + '\'' +
                ", videoLength='" + videoLength + '\'' +
                ", viewCount='" + viewCount + '\'' +
                ", participateNum='" + participateNum + '\'' +
                ", startDate='" + startDate + '\'' +
                ", endDate='" + endDate + '\'' +
                ", startHour='" + startHour + '\'' +
                ", endHour='" + endHour + '\'' +
                '}';
    }
}
