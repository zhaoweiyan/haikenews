package com.lcworld.haiwainet.ui.home.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

public class ReplyCommentBean extends BaseResponse {
    /**
     * code : 200
     * message : OK
     * data : {"id":16552709939400704,"commentId":0,"mediaId":132906,"pgcId":0,"mediaType":"ugc","mediaName":null,"mediaGender":null,"mediaIcon":null,"mediaSignature":null,"toMediaId":null,"toPgcId":null,"toMediaType":null,"toMediaName":null,"toMediaGender":null,"toMediaIcon":null,"toMediaSignature":null,"content":"测试","productCode":null,"sourceType":"SUT02","parentId":null,"longitude":0,"latitude":0,"address":"","isAuthor":0,"auditStatus":1,"status":0,"createTime":1572855273584,"updateTime":1572855273584,"upCount":null,"isUp":null}
     */

    private DataBean data;


    public DataBean getData() {
        return data;
    }

    public void setData(DataBean data) {
        this.data = data;
    }

    public static class DataBean {
        /**
         * id : 16552709939400704
         * commentId : 0
         * mediaId : 132906
         * pgcId : 0
         * mediaType : ugc
         * mediaName : null
         * mediaGender : null
         * mediaIcon : null
         * mediaSignature : null
         * toMediaId : null
         * toPgcId : null
         * toMediaType : null
         * toMediaName : null
         * toMediaGender : null
         * toMediaIcon : null
         * toMediaSignature : null
         * content : 测试
         * productCode : null
         * sourceType : SUT02
         * parentId : null
         * longitude : 0.0
         * latitude : 0.0
         * address :
         * isAuthor : 0
         * auditStatus : 1
         * status : 0
         * createTime : 1572855273584
         * updateTime : 1572855273584
         * upCount : null
         * isUp : null
         */

        private String id;
        private String commentId;
        private String mediaId;
        private String pgcId;
        private String mediaType;
        private String mediaName;
        private String mediaGender;
        private String mediaIcon;
        private String mediaSignature;
        private String toMediaId;
        private String toPgcId;
        private String toMediaType;
        private String toMediaName;
        private String toMediaGender;
        private String toMediaIcon;
        private String toMediaIsAuthor;
        private String toMediaSignature;
        private String content;
        private String productCode;
        private String sourceType;
        private String parentId;
        private double longitude;
        private double latitude;
        private String address;
        private int isAuthor;
        private String auditStatus;
        private int status;
        private long createTime;
        private String createTimeStamp;
        private long updateTime;
        private String upCount;
        private String isUp;
        private int position;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getCommentId() {
            return commentId;
        }

        public void setCommentId(String commentId) {
            this.commentId = commentId;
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

        public String getCreateTimeStamp() {
            return createTimeStamp;
        }

        public void setCreateTimeStamp(String createTimeStamp) {
            this.createTimeStamp = createTimeStamp;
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

        public String getToMediaGender() {
            return toMediaGender;
        }

        public void setToMediaGender(String toMediaGender) {
            this.toMediaGender = toMediaGender;
        }

        public String getToMediaIcon() {
            return toMediaIcon;
        }

        public void setToMediaIcon(String toMediaIcon) {
            this.toMediaIcon = toMediaIcon;
        }

        public String getToMediaIsAuthor() {
            return toMediaIsAuthor;
        }

        public void setToMediaIsAuthor(String toMediaIsAuthor) {
            this.toMediaIsAuthor = toMediaIsAuthor;
        }

        public String getToMediaSignature() {
            return toMediaSignature;
        }

        public void setToMediaSignature(String toMediaSignature) {
            this.toMediaSignature = toMediaSignature;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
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

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public int getIsAuthor() {
            return isAuthor;
        }

        public void setIsAuthor(int isAuthor) {
            this.isAuthor = isAuthor;
        }

        public String getAuditStatus() {
            return auditStatus;
        }

        public void setAuditStatus(String auditStatus) {
            this.auditStatus = auditStatus;
        }

        public int getStatus() {
            return status;
        }

        public void setStatus(int status) {
            this.status = status;
        }

        public long getCreateTime() {
            return createTime;
        }

        public void setCreateTime(long createTime) {
            this.createTime = createTime;
        }

        public long getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(long updateTime) {
            this.updateTime = updateTime;
        }

        public String getUpCount() {
            return upCount;
        }

        public void setUpCount(String upCount) {
            this.upCount = upCount;
        }

        public String getIsUp() {
            return isUp;
        }

        public void setIsUp(String isUp) {
            this.isUp = isUp;
        }

        public int getPosition() {
            return position;
        }

        public void setPosition(int position) {
            this.position = position;
        }
    }
}
