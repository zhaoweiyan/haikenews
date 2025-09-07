package com.lcworld.haiwainet.ui.home.bean.newspapers;

import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.home.holder.ContentDetailsType;

import java.util.List;

public class AdVertBean implements WrapContent {
    /**
     * 广告位id
     */
    private String positionId;
    /**
     * 订单id---用与举报接口
     */
    private long orderId;

    private int materialId;
    /**
     * 物料内容id---用与不感兴趣接口
     */
    private int materialContentId;
    /**
     * 比例
     */
    private String proportion;
    private int width;
    private int height;
    /**
     * 投放数量
     */
    private int deliveryNum;
    /**
     * 展示时长
     */
    private int displayDuration=0;
    /**
     * 平台类型，1：APP，2：WEB，3：H5，4：小程序，5：腾讯广告，6：广点通
     */
    private int platformType;
    /**
     * 广告类型，1：通栏广告，2：矩形广告，3：文字广告，4：按钮广告
     */
    private int advertType;
    private String title;
    /**
     * 上传的素材类型：1:图片，2:视频
     */
    private int materialType;
    /**
     * 品牌推广内容
     */
    private String brand;
    /**
     * 标签类型,1:广告，2:推广，3:无
     */
    private int tagType;
    /**
     * 标签名称,tagName是什么，标签显示什么，广告、推广等 或者不显示
     */
    private String tagName;
    /**
     * 是否显示物料标题，0:否，1:是
     */
    private int showTitle;
    /**
     * 播放模式，仅适用于视频，1:自动播放，2:点击播放
     */
    private int playMode;
    /**
     * 是否循环播放，仅适用于视频，0:否，1:是
     */
    private int loopPlay;
    /**
     * 图片或者视频地址
     */
    private String materialUrl;
    /**
     * 封面图
     */
    private String materialImg;
    /**
     * 跳转id,例如：小程序时用
     */
    private String jumpId;
    /**
     * 跳转类型，0:无，1：链接，2:微信小程序
     */
    private int jumpType;
    /**
     * 品牌推广内容
     */
    private String jumpUrl;
    /**
     * 广告类型Id
     */
    private String categoryTypeId;
    /**
     * 广告类型名称
     */
    private String categoryTypeName;
    /**
     * 摘要
     */
    private String summary;
    /**
     * 打开类型，1:外置浏览器打开,2;客户端原生也打开,3:内嵌浏览器打开
     */
    private String openType;
    /**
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

    /**
     * 信息流位置
     * @return
     */
    private int flowLocation;

    /**
     * 播放时长
     * @return
     */
    private String  materialDuration;

    /**
     * 发布时间
     * @return
     */
    private long publishTime=0l;
    private String playNum;

    public String getMaterialImg() {
        return materialImg;
    }

    public void setMaterialImg(String materialImg) {
        this.materialImg = materialImg;
    }

    public String getPlayNum() {
        return playNum;
    }

    public void setPlayNum(String playNum) {
        this.playNum = playNum;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getOpenType() {
        return openType;
    }

    public void setOpenType(String openType) {
        this.openType = openType;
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

    // Getter and Setter methods for Data class
    public String getPositionId() {
        return positionId;
    }

    public void setPositionId(String positionId) {
        this.positionId = positionId;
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

    public int getMaterialContentId() {
        return materialContentId;
    }

    public void setMaterialContentId(int materialContentId) {
        this.materialContentId = materialContentId;
    }

    public String getProportion() {
        return proportion;
    }

    public void setProportion(String proportion) {
        this.proportion = proportion;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getDeliveryNum() {
        return deliveryNum;
    }

    public void setDeliveryNum(int deliveryNum) {
        this.deliveryNum = deliveryNum;
    }

    public int getDisplayDuration() {
        return displayDuration;
    }

    public void setDisplayDuration(int displayDuration) {
        this.displayDuration = displayDuration;
    }

    public int getPlatformType() {
        return platformType;
    }

    public void setPlatformType(int platformType) {
        this.platformType = platformType;
    }

    public int getAdvertType() {
        return advertType;
    }

    public void setAdvertType(int advertType) {
        this.advertType = advertType;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getMaterialType() {
        return materialType;
    }

    public void setMaterialType(int materialType) {
        this.materialType = materialType;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getTagType() {
        return tagType;
    }

    public void setTagType(int tagType) {
        this.tagType = tagType;
    }

    public String getTagName() {
        return tagName;
    }

    public void setTagName(String tagName) {
        this.tagName = tagName;
    }

    public int getShowTitle() {
        return showTitle;
    }

    public void setShowTitle(int showTitle) {
        this.showTitle = showTitle;
    }

    public int getPlayMode() {
        return playMode;
    }

    public void setPlayMode(int playMode) {
        this.playMode = playMode;
    }

    public int getLoopPlay() {
        return loopPlay;
    }

    public void setLoopPlay(int loopPlay) {
        this.loopPlay = loopPlay;
    }

    public String getMaterialUrl() {
        return materialUrl;
    }

    public void setMaterialUrl(String materialUrl) {
        this.materialUrl = materialUrl;
    }

    public String getJumpId() {
        return jumpId;
    }

    public void setJumpId(String jumpId) {
        this.jumpId = jumpId;
    }

    public int getJumpType() {
        return jumpType;
    }

    public void setJumpType(int jumpType) {
        this.jumpType = jumpType;
    }

    public String getJumpUrl() {
        return jumpUrl;
    }

    public void setJumpUrl(String jumpUrl) {
        this.jumpUrl = jumpUrl;
    }

    public String getCategoryTypeId() {
        return categoryTypeId;
    }

    public void setCategoryTypeId(String categoryTypeId) {
        this.categoryTypeId = categoryTypeId;
    }

    public String getCategoryTypeName() {
        return categoryTypeName;
    }

    public void setCategoryTypeName(String categoryTypeName) {
        this.categoryTypeName = categoryTypeName;
    }

    public int getFlowLocation() {
        return flowLocation;
    }

    public void setFlowLocation(int flowLocation) {
        this.flowLocation = flowLocation;
    }

    public String getMaterialDuration() {
        return materialDuration;
    }

    public void setMaterialDuration(String materialDuration) {
        this.materialDuration = materialDuration;
    }

    public long getPublishTime() {
        return publishTime;
    }

    public void setPublishTime(long publishTime) {
        this.publishTime = publishTime;
    }
}
