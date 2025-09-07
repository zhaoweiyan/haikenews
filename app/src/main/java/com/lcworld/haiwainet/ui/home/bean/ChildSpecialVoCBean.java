package com.lcworld.haiwainet.ui.home.bean;

import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.io.Serializable;
import java.util.List;

/**
 * Created by yangxeu on 18/1/20.
 */

public class ChildSpecialVoCBean implements Serializable {
    private ColumnSpecial columnSpecial;
    private List<SpecialNews> subSpecialList;

    public ColumnSpecial getColumnSpecial() {
        return columnSpecial;
    }

    public void setColumnSpecial(ColumnSpecial columnSpecial) {
        this.columnSpecial = columnSpecial;
    }

    public List<SpecialNews> getSubSpecialList() {
        return subSpecialList;
    }

    public void setSubSpecialList(List<SpecialNews> subSpecialList) {
        this.subSpecialList = subSpecialList;
    }

    public class ColumnSpecial {
        private int auditstatus;
        private String createTime;
        private String creatorId;
        private int current;
        private String endTime;
        private String flowId;
        private String imeiCode;
        private String imgUrl;  //封面图
        private String thumbnail;  //详情banner图
        private String keywords;
        private String lastModifyTime;
        private String parentCode;
        private int priority;
        private String productCode;
        private String productId;
        private String productName;
        private String shareUrl;
        private String showType;
        private int size;
        private int sortNum;
        private String specialCode;
        private String specialColumnId;
        private String specialLastTime;
        private String specialName;
        private String startTime;
        private int status;
        private String summary;
        private List<String> channelId;

        public List<String> getChannelId() {
            return channelId;
        }

        public void setChannelId(List<String> channelId) {
            this.channelId = channelId;
        }

        public String getThumbnail() {
            return thumbnail;
        }

        public void setThumbnail(String thumbnail) {
            this.thumbnail = thumbnail;
        }

        public int getAuditstatus() {
            return auditstatus;
        }

        public void setAuditstatus(int auditstatus) {
            this.auditstatus = auditstatus;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public String getCreatorId() {
            return creatorId;
        }

        public void setCreatorId(String creatorId) {
            this.creatorId = creatorId;
        }

        public int getCurrent() {
            return current;
        }

        public void setCurrent(int current) {
            this.current = current;
        }

        public String getEndTime() {
            return endTime;
        }

        public void setEndTime(String endTime) {
            this.endTime = endTime;
        }

        public String getFlowId() {
            return flowId;
        }

        public void setFlowId(String flowId) {
            this.flowId = flowId;
        }

        public String getImeiCode() {
            return imeiCode;
        }

        public void setImeiCode(String imeiCode) {
            this.imeiCode = imeiCode;
        }

        public String getImgUrl() {
            return imgUrl;
        }

        public void setImgUrl(String imgUrl) {
            this.imgUrl = imgUrl;
        }

        public String getKeywords() {
            return keywords;
        }

        public void setKeywords(String keywords) {
            this.keywords = keywords;
        }

        public String getLastModifyTime() {
            return lastModifyTime;
        }

        public void setLastModifyTime(String lastModifyTime) {
            this.lastModifyTime = lastModifyTime;
        }

        public String getParentCode() {
            return parentCode;
        }

        public void setParentCode(String parentCode) {
            this.parentCode = parentCode;
        }

        public int getPriority() {
            return priority;
        }

        public void setPriority(int priority) {
            this.priority = priority;
        }

        public String getProductCode() {
            return productCode;
        }

        public void setProductCode(String productCode) {
            this.productCode = productCode;
        }

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getProductName() {
            return productName;
        }

        public void setProductName(String productName) {
            this.productName = productName;
        }

        public String getShareUrl() {
            return shareUrl;
        }

        public void setShareUrl(String shareUrl) {
            this.shareUrl = shareUrl;
        }

        public String getShowType() {
            return showType;
        }

        public void setShowType(String showType) {
            this.showType = showType;
        }

        public int getSize() {
            return size;
        }

        public void setSize(int size) {
            this.size = size;
        }

        public int getSortNum() {
            return sortNum;
        }

        public void setSortNum(int sortNum) {
            this.sortNum = sortNum;
        }

        public String getSpecialCode() {
            return specialCode;
        }

        public void setSpecialCode(String specialCode) {
            this.specialCode = specialCode;
        }

        public String getSpecialColumnId() {
            return specialColumnId;
        }

        public void setSpecialColumnId(String specialColumnId) {
            this.specialColumnId = specialColumnId;
        }

        public String getSpecialLastTime() {
            return specialLastTime;
        }

        public void setSpecialLastTime(String specialLastTime) {
            this.specialLastTime = specialLastTime;
        }

        public String getSpecialName() {
            return specialName;
        }

        public void setSpecialName(String specialName) {
            this.specialName = specialName;
        }

        public String getStartTime() {
            return startTime;
        }

        public void setStartTime(String startTime) {
            this.startTime = startTime;
        }

        public int getStatus() {
            return status;
        }

        public void setStatus(int status) {
            this.status = status;
        }

        public String getSummary() {
            return summary;
        }

        public void setSummary(String summary) {
            this.summary = summary;
        }
    }

    public class SpecialNews {
        private List<BaseSearchBean> newsInfoList;
        private String parentCode;
        private String specialCode;
        private int sortNum;
        private String specialName;

        public List<BaseSearchBean> getNewsInfoList() {
            return newsInfoList;
        }

        public void setNewsInfoList(List<BaseSearchBean> newsInfoList) {
            this.newsInfoList = newsInfoList;
        }

        public String getParentCode() {
            return parentCode;
        }

        public void setParentCode(String parentCode) {
            this.parentCode = parentCode;
        }

        public String getSpecialCode() {
            return specialCode;
        }

        public void setSpecialCode(String specialCode) {
            this.specialCode = specialCode;
        }

        public int getSortNum() {
            return sortNum;
        }

        public void setSortNum(int sortNum) {
            this.sortNum = sortNum;
        }

        public String getSpecialName() {
            return specialName;
        }

        public void setSpecialName(String specialName) {
            this.specialName = specialName;
        }
    }
}
