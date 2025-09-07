package com.lcworld.haiwainet.ui.home.bean;

import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.util.StringUtil;

import java.io.Serializable;
import java.util.List;

public class CommentListBean extends BaseResponse implements Serializable {

    /**
     * code : 200
     * message : ok
     * data : [{"country":"中国","releaseTime":"2019-01-01 01:01:01","relatedRealMediaId":"1","upCount":0,"replyList":[{"country":"中国","releaseTime":"2019-01-01 01:01:01","toMediaType":"ugc","relatedPgcId":"1","relatedRealMediaId":"1","upCount":0,"mediaId":"101","content":"这是一个作者对评论的回复","isAuthor":"1","relatedType":"CT001","toMediaId":"101","countryCode":"86","isSelected":"0","mediaIdentificationType":"1","id":"4","contentType":"CT013","pgcId":"1","mediaName":"pgc媒体号1","relatedMediaId":"101","docType":"comment","realMediaId":"1","toMediaName":"ugc媒体号101","mediaType":"pgc","relatedCover":"https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG","toContent":"这是一个对图文的评论，这是一个精选的评论","relatedId":"1","mediaIcon":"https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG","createTime":"2019-01-01 01:01:01","toMediaIcon":"https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG","commentId":"2","relatedTitle":"文章的标题","relatedMediaType":"pgc","toRealMediaId":"101"},{"country":"中国","releaseTime":"2019-01-01 01:01:01","toMediaType":"ugc","relatedPgcId":"1","relatedRealMediaId":"1","upCount":0,"mediaId":"101","content":"这是一个作者对回复的回复","isAuthor":"1","relatedType":"CT001","toMediaId":"102","countryCode":"86","isSelected":"0","replyId":"5","mediaIdentificationType":"1","id":"6","contentType":"CT013","pgcId":"1","mediaName":"pgc媒体号1","relatedMediaId":"101","docType":"comment","realMediaId":"1","toMediaName":"ugc媒体号102","mediaType":"pgc","relatedCover":"https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG","toContent":"这是一个普通的评论的回复","relatedId":"1","mediaIcon":"https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG","createTime":"2019-01-01 01:01:01","toMediaIcon":"https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG","commentId":"2","relatedTitle":"文章的标题","relatedMediaType":"pgc","toRealMediaId":"102"},{"country":"中国","releaseTime":"2019-01-01 01:01:01","toMediaType":"ugc","relatedPgcId":"1","relatedRealMediaId":"1","upCount":0,"mediaId":"102","content":"这是一个普通的评论的回复","isAuthor":"0","relatedType":"CT001","toMediaId":"101","countryCode":"86","isSelected":"0","id":"4","contentType":"CT013","mediaName":"ugc媒体号102","relatedMediaId":"101","docType":"comment","realMediaId":"102","toMediaName":"ugc媒体号101","mediaType":"ugc","relatedCover":"https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG","toContent":"这是一个对图文的评论，这是一个精选的评论","relatedId":"1","mediaIcon":"https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG","createTime":"2019-01-01 01:01:01","toMediaIcon":"https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG","commentId":"2","relatedTitle":"文章的标题","relatedMediaType":"pgc","toRealMediaId":"101"}],"mediaId":"101","content":"这是一个对图文的评论，这是一个精选的评论","isAuthor":"0","relatedType":"CT001","countryCode":"86","isSelected":"1","id":"2","contentType":"CT010","mediaName":"ugc媒体号101","relatedMediaId":"101","docType":"comment","realMediaId":"101","collectCount":0,"mediaType":"ugc","relatedCover":"https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG","relatedId":"1","commentCount":0,"playCount":0,"mediaIcon":"https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG","createTime":"2019-01-01 01:01:01","relatedTitle":"文章的标题","relatedMediaType":"ugc"}]
     * meta : {"total":1,"size":10,"pages":1,"current":1}
     */

    private List<DataBean> data;

    public List<DataBean> getData() {
        return data;
    }

    public void setData(List<DataBean> data) {
        this.data = data;
    }


    public static class DataBean implements Serializable {
        public DataBean(String country, int upCount, String mediaId, String content,
                        String isAuthor, String mediaName, String mediaType, String mediaIcon,
                        String toMediaName, String toMediaType, String toMediaIsAuthor, String toMediaIcon, int mediaIsIdentification,
                        long createTimeStamp, String id, String replyId, String commentType) {
            this.country = country;
            this.upCount = upCount;
            this.mediaId = mediaId;
            this.content = content;
            this.isAuthor = isAuthor;
            this.mediaName = mediaName;
            this.mediaType = mediaType;
            this.mediaIcon = mediaIcon;
            this.toMediaName = toMediaName;
            this.toMediaType = toMediaType;
            this.toMediaIsAuthor = toMediaIsAuthor;
            this.createTimeStamp = createTimeStamp;
            this.mediaIsIdentification = mediaIsIdentification;
            this.id = id;
            this.auditStatus = "AUDIT-00";
            this.toMediaIcon = toMediaIcon;
            this.commentType = commentType;
            this.commentOptions = commentType;
            this.replyId = replyId;
        }

        public DataBean(String country, int upCount, long createTimeStamp,
                        String content, String isAuthor, String mediaName,
                        String mediaType, String mediaId, String mediaIcon, int mediaIsIdentification,
                        String id, String commentType) {
            this.country = country;
            this.auditStatus = "AUDIT-00";
            this.upCount = upCount;
            this.createTimeStamp = createTimeStamp;
            this.content = content;
            this.isAuthor = isAuthor;
            this.mediaName = mediaName;
            this.mediaType = mediaType;
            this.mediaId = mediaId;
            this.mediaIcon = mediaIcon;
            this.commentType = commentType;
            this.commentOptions = commentType;
            this.mediaIsIdentification = mediaIsIdentification;
            this.id = id;

        }

        /**
         * auditStatus：AUDIT-01  AUDIT-00审核中 AUDIT-01通过  AUDIT-02未通过  AUDIT-03草稿
         * country : 中国
         * releaseTime : 2019-01-01 01:01:01
         * relatedRealMediaId : 1
         * upCount : 0
         * replyList : [{"country":"中国","releaseTime":"2019-01-01 01:01:01","toMediaType":"ugc","relatedPgcId":"1","relatedRealMediaId":"1","upCount":0,"mediaId":"101","content":"这是一个作者对评论的回复","isAuthor":"1","relatedType":"CT001","toMediaId":"101","countryCode":"86","isSelected":"0","mediaIdentificationType":"1","id":"4","contentType":"CT013","pgcId":"1","mediaName":"pgc媒体号1","relatedMediaId":"101","docType":"comment","realMediaId":"1","toMediaName":"ugc媒体号101","mediaType":"pgc","relatedCover":"https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG","toContent":"这是一个对图文的评论，这是一个精选的评论","relatedId":"1","mediaIcon":"https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG","createTime":"2019-01-01 01:01:01","toMediaIcon":"https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG","commentId":"2","relatedTitle":"文章的标题","relatedMediaType":"pgc","toRealMediaId":"101"},{"country":"中国","releaseTime":"2019-01-01 01:01:01","toMediaType":"ugc","relatedPgcId":"1","relatedRealMediaId":"1","upCount":0,"mediaId":"101","content":"这是一个作者对回复的回复","isAuthor":"1","relatedType":"CT001","toMediaId":"102","countryCode":"86","isSelected":"0","replyId":"5","mediaIdentificationType":"1","id":"6","contentType":"CT013","pgcId":"1","mediaName":"pgc媒体号1","relatedMediaId":"101","docType":"comment","realMediaId":"1","toMediaName":"ugc媒体号102","mediaType":"pgc","relatedCover":"https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG","toContent":"这是一个普通的评论的回复","relatedId":"1","mediaIcon":"https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG","createTime":"2019-01-01 01:01:01","toMediaIcon":"https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG","commentId":"2","relatedTitle":"文章的标题","relatedMediaType":"pgc","toRealMediaId":"102"},{"country":"中国","releaseTime":"2019-01-01 01:01:01","toMediaType":"ugc","relatedPgcId":"1","relatedRealMediaId":"1","upCount":0,"mediaId":"102","content":"这是一个普通的评论的回复","isAuthor":"0","relatedType":"CT001","toMediaId":"101","countryCode":"86","isSelected":"0","id":"4","contentType":"CT013","mediaName":"ugc媒体号102","relatedMediaId":"101","docType":"comment","realMediaId":"102","toMediaName":"ugc媒体号101","mediaType":"ugc","relatedCover":"https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG","toContent":"这是一个对图文的评论，这是一个精选的评论","relatedId":"1","mediaIcon":"https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG","createTime":"2019-01-01 01:01:01","toMediaIcon":"https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG","commentId":"2","relatedTitle":"文章的标题","relatedMediaType":"pgc","toRealMediaId":"101"}]
         * mediaId : 101
         * content : 这是一个对图文的评论，这是一个精选的评论
         * isAuthor : 0
         * relatedType : CT001
         * countryCode : 86
         * isSelected : 1
         * id : 2
         * contentType : CT010
         * mediaName : ugc媒体号101
         * relatedMediaId : 101
         * docType : comment
         * realMediaId : 101
         * collectCount : 0
         * mediaType : ugc
         * relatedCover : https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG
         * relatedId : 1
         * commentCount : 0
         * playCount : 0
         * mediaIcon : https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG
         * createTime : 2019-01-01 01:01:01
         * relatedTitle : 文章的标题
         * relatedMediaType : ugc
         */

        private String auditStatus;
        private String country;
        private String releaseTime;
        private String relatedRealMediaId;
        private int upCount = 0;
        private String mediaId;
        private String content;
        private String isAuthor;
        private String commentType;
        private String commentOptions;
        private String relatedType;
        private String countryCode;
        private String isSelected;
        private String id;
        private String contentType;
        private String mediaName;
        private String relatedMediaId;
        private String docType;
        private String realMediaId;
        private String collectCount;
        private String mediaType;
        private String relatedCover;
        private String relatedId;
        private int commentCount;
        private int playCount;
        private String mediaIcon;
        private String createTime;
        private String relatedTitle;
        private String relatedMediaType;

        private String contentCode;
        private String districtCode;
        private String toMediaType;
        private String toPgcId;
        private String relatedPgcId;
        private String cityCode;
        private String cityName;
        private String toMediaId;
        private String toMediaIsAuthor;
        public boolean isUp;
        private String replyId;
        private String pgcId;
        private String mediaIdentificationType;
        private String toMediaIdentificationType;
        private int toMediaIsIdentification;
        private String districtName;
        private String provinceCode;
        private long createTimeStamp;
        private String toMediaName;
        private long releaseTimeStamp;
        private String toMediaIcon;
        private String commentId;
        private String countryName;
        private String provinceName;
        private int mediaIsIdentification;
        private List<ReplyListBean> commentReply;
        private List<ReplyListBean> replyList;

        public String getCountry() {
            return country;
        }

        public void setCountry(String country) {
            this.country = country;
        }

        public String getReleaseTime() {
            return releaseTime;
        }

        public void setReleaseTime(String releaseTime) {
            this.releaseTime = releaseTime;
        }

        public String getRelatedRealMediaId() {
            return relatedRealMediaId;
        }

        public void setRelatedRealMediaId(String relatedRealMediaId) {
            this.relatedRealMediaId = relatedRealMediaId;
        }

        public String getAuditStatus() {
            return auditStatus;
        }

        public void setAuditStatus(String auditStatus) {
            this.auditStatus = auditStatus;
        }


        public boolean isNoClick() {
            if(auditStatus==null||StringUtil.setStrText(auditStatus).equals(Constants.AuditStatus_PASS)){
                return false;
            }else{
                return true;
            }
        }


        public int getUpCount() {
            return upCount;
        }

        public void setUpCount(int upCount) {
            this.upCount = upCount;
        }

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public String getIsAuthor() {
            return isAuthor;
        }

        public void setIsAuthor(String isAuthor) {
            this.isAuthor = isAuthor;
        }

        public String getRelatedType() {
            return relatedType;
        }

        public void setRelatedType(String relatedType) {
            this.relatedType = relatedType;
        }

        public String getCountryCode() {
            return countryCode;
        }

        public void setCountryCode(String countryCode) {
            this.countryCode = countryCode;
        }

        public String getIsSelected() {
            return isSelected;
        }

        public void setIsSelected(String isSelected) {
            this.isSelected = isSelected;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getContentType() {
            return contentType;
        }

        public void setContentType(String contentType) {
            this.contentType = contentType;
        }

        public String getMediaName() {
            return mediaName;
        }

        public void setMediaName(String mediaName) {
            this.mediaName = mediaName;
        }

        public String getRelatedMediaId() {
            return relatedMediaId;
        }

        public void setRelatedMediaId(String relatedMediaId) {
            this.relatedMediaId = relatedMediaId;
        }

        public String getDocType() {
            return docType;
        }

        public void setDocType(String docType) {
            this.docType = docType;
        }

        public String getRealMediaId() {
            return realMediaId;
        }

        public void setRealMediaId(String realMediaId) {
            this.realMediaId = realMediaId;
        }

        public String getCollectCount() {
            return collectCount;
        }

        public void setCollectCount(String collectCount) {
            this.collectCount = collectCount;
        }

        public String getMediaType() {
            return mediaType;
        }

        public void setMediaType(String mediaType) {
            this.mediaType = mediaType;
        }

        public String getRelatedCover() {
            return relatedCover;
        }

        public void setRelatedCover(String relatedCover) {
            this.relatedCover = relatedCover;
        }

        public String getRelatedId() {
            return relatedId;
        }

        public void setRelatedId(String relatedId) {
            this.relatedId = relatedId;
        }

        public int getCommentCount() {
            return commentCount;
        }

        public void setCommentCount(int commentCount) {
            this.commentCount = commentCount;
        }

        public int getPlayCount() {
            return playCount;
        }

        public void setPlayCount(int playCount) {
            this.playCount = playCount;
        }

        public String getMediaIcon() {
            return mediaIcon;
        }

        public void setMediaIcon(String mediaIcon) {
            this.mediaIcon = mediaIcon;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public String getRelatedTitle() {
            return relatedTitle;
        }

        public void setRelatedTitle(String relatedTitle) {
            this.relatedTitle = relatedTitle;
        }

        public String getRelatedMediaType() {
            return relatedMediaType;
        }

        public void setRelatedMediaType(String relatedMediaType) {
            this.relatedMediaType = relatedMediaType;
        }

        public String getContentCode() {
            return contentCode;
        }

        public void setContentCode(String contentCode) {
            this.contentCode = contentCode;
        }

        public String getDistrictCode() {
            return districtCode;
        }

        public void setDistrictCode(String districtCode) {
            this.districtCode = districtCode;
        }

        public String getToMediaType() {
            return toMediaType;
        }

        public void setToMediaType(String toMediaType) {
            this.toMediaType = toMediaType;
        }

        public String getToPgcId() {
            return toPgcId;
        }

        public void setToPgcId(String toPgcId) {
            this.toPgcId = toPgcId;
        }

        public String getRelatedPgcId() {
            return relatedPgcId;
        }

        public void setRelatedPgcId(String relatedPgcId) {
            this.relatedPgcId = relatedPgcId;
        }

        public String getCityCode() {
            return cityCode;
        }

        public void setCityCode(String cityCode) {
            this.cityCode = cityCode;
        }

        public String getCityName() {
            return cityName;
        }

        public void setCityName(String cityName) {
            this.cityName = cityName;
        }

        public String getToMediaId() {
            return toMediaId;
        }

        public void setToMediaId(String toMediaId) {
            this.toMediaId = toMediaId;
        }

        public String getToMediaIsAuthor() {
            return toMediaIsAuthor;
        }

        public void setToMediaIsAuthor(String toMediaIsAuthor) {
            this.toMediaIsAuthor = toMediaIsAuthor;
        }

        public boolean isUp() {
            return isUp;
        }

        public void setUp(boolean up) {
            isUp = up;
        }

        public String getReplyId() {
            return replyId;
        }

        public void setReplyId(String replyId) {
            this.replyId = replyId;
        }

        public String getMediaIdentificationType() {
            return mediaIdentificationType;
        }

        public void setMediaIdentificationType(String mediaIdentificationType) {
            this.mediaIdentificationType = mediaIdentificationType;
        }

        public String getToMediaIdentificationType() {
            return toMediaIdentificationType;
        }

        public void setToMediaIdentificationType(String toMediaIdentificationType) {
            this.toMediaIdentificationType = toMediaIdentificationType;
        }

        public int getToMediaIsIdentification() {
            return toMediaIsIdentification;
        }

        public void setToMediaIsIdentification(int toMediaIsIdentification) {
            this.toMediaIsIdentification = toMediaIsIdentification;
        }

        public String getDistrictName() {
            return districtName;
        }

        public void setDistrictName(String districtName) {
            this.districtName = districtName;
        }

        public long getCreateTimeStamp() {
            return createTimeStamp;
        }

        public void setCreateTimeStamp(long createTimeStamp) {
            this.createTimeStamp = createTimeStamp;
        }

        public String getPgcId() {
            return pgcId;
        }

        public void setPgcId(String pgcId) {
            this.pgcId = pgcId;
        }

        public String getProvinceCode() {
            return provinceCode;
        }

        public void setProvinceCode(String provinceCode) {
            this.provinceCode = provinceCode;
        }

        public String getToMediaName() {
            return toMediaName;
        }

        public void setToMediaName(String toMediaName) {
            this.toMediaName = toMediaName;
        }

        public long getReleaseTimeStamp() {
            return releaseTimeStamp;
        }

        public void setReleaseTimeStamp(long releaseTimeStamp) {
            this.releaseTimeStamp = releaseTimeStamp;
        }

        public String getToMediaIcon() {
            return toMediaIcon;
        }

        public void setToMediaIcon(String toMediaIcon) {
            this.toMediaIcon = toMediaIcon;
        }

        public String getCommentId() {
            return commentId;
        }

        public void setCommentId(String commentId) {
            this.commentId = commentId;
        }

        public String getCountryName() {
            return countryName;
        }

        public void setCountryName(String countryName) {
            this.countryName = countryName;
        }

        public String getProvinceName() {
            return provinceName;
        }

        public void setProvinceName(String provinceName) {
            this.provinceName = provinceName;
        }

        public int getMediaIsIdentification() {
            return mediaIsIdentification;
        }

        public void setMediaIsIdentification(int mediaIsIdentification) {
            this.mediaIsIdentification = mediaIsIdentification;
        }

        public String getCommentType() {
            return commentType;
        }

        public void setCommentType(String commentType) {
            this.commentType = commentType;
        }

        public String getCommentOptions() {
            return commentOptions;
        }

        public void setCommentOptions(String commentOptions) {
            this.commentOptions = commentOptions;
        }

        public List<ReplyListBean> getReplyList() {
            return replyList;
        }

        public void setReplyList(List<ReplyListBean> replyList) {
            this.replyList = replyList;
        }

        public List<ReplyListBean> getCommentReply() {
            return commentReply;
        }

        public void setCommentReply(List<ReplyListBean> commentReply) {
            this.commentReply = commentReply;
        }

        public static class ReplyListBean {
            public ReplyListBean(String country, long createTimeStamp, String content, String isAuthor, String mediaName, String mediaIcon, String mediaId, String mediaType, String toMediaName, String toMediaIcon, String toMediaId, String toMediaIsAuthor, String toMediaType, String id, int mediaIsIdentification, boolean isUp, String replyId) {
                this.country = country;
                this.auditStatus = "AUDIT-00";
                this.createTimeStamp = createTimeStamp;
                this.content = content;
                this.isAuthor = isAuthor;
                this.mediaName = mediaName;
                this.mediaIcon = mediaIcon;
                this.mediaId = mediaId;
                this.mediaType = mediaType;
                this.toMediaName = toMediaName;
                this.toMediaIcon = toMediaIcon;
                this.toMediaId = toMediaId;
                this.toMediaIsAuthor = toMediaIsAuthor;
                this.toMediaType = toMediaType;
                this.id = id;
                this.mediaIsIdentification = mediaIsIdentification;
                this.isUp = isUp;
                this.replyId = replyId;
            }

            /**
             * auditStatus：AUDIT-01  AUDIT-00审核中 AUDIT-01通过  AUDIT-02未通过  AUDIT-03草稿
             * country : 中国
             * releaseTime : 2019-01-01 01:01:01
             * toMediaType : ugc
             * relatedPgcId : 1
             * relatedRealMediaId : 1
             * upCount : 0
             * mediaId : 101
             * content : 这是一个作者对评论的回复
             * isAuthor : 1
             * relatedType : CT001
             * toMediaId : 101
             * countryCode : 86
             * isSelected : 0
             * mediaIdentificationType : 1
             * id : 4
             * contentType : CT013
             * pgcId : 1
             * mediaName : pgc媒体号1
             * relatedMediaId : 101
             * docType : comment
             * realMediaId : 1
             * toMediaName : ugc媒体号101
             * mediaType : pgc
             * relatedCover : https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG
             * toContent : 这是一个对图文的评论，这是一个精选的评论
             * relatedId : 1
             * mediaIcon : https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG
             * createTime : 2019-01-01 01:01:01
             * toMediaIcon : https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG
             * commentId : 2
             * relatedTitle : 文章的标题
             * relatedMediaType : pgc
             * toRealMediaId : 101
             * replyId : 5
             */
            private String auditStatus;
            private String country;
            private String releaseTime;
            private String releaseTimeStamp;
            private String toMediaType;
            private String relatedPgcId;
            private String relatedRealMediaId;
            private int upCount;
            private String mediaId;
            private String content;
            private String isAuthor;

            private String relatedType;
            private String toMediaId;
            private String countryCode;
            private String countryName;
            private String isSelected;
            private String mediaIdentificationType;
            private String id;
            private String contentType;
            private String pgcId;
            private String mediaName;
            private String relatedMediaId;
            private String docType;
            private String realMediaId;
            private String toMediaName;
            private String mediaType;
            private String relatedCover;
            private String toContent;
            private String relatedId;
            private String toPgcId;
            private String mediaIcon;
            private String createTime;
            private long createTimeStamp;
            private String toMediaIcon;
            private String commentId;
            private String relatedTitle;
            private String relatedMediaType;
            private String toRealMediaId;
            private String replyId;
            private String parentId;
            public boolean isUp;
            private String toMediaIsAuthor;
            private int mediaIsIdentification;
            private int toMediaIsIdentification;

            public String getCountry() {
                return country;
            }

            public void setCountry(String country) {
                this.country = country;
            }

            public String getReleaseTime() {
                return releaseTime;
            }

            public void setReleaseTime(String releaseTime) {
                this.releaseTime = releaseTime;
            }

            public String getToMediaType() {
                return toMediaType;
            }

            public void setToMediaType(String toMediaType) {
                this.toMediaType = toMediaType;
            }

            public String getRelatedPgcId() {
                return relatedPgcId;
            }

            public void setRelatedPgcId(String relatedPgcId) {
                this.relatedPgcId = relatedPgcId;
            }

            public String getRelatedRealMediaId() {
                return relatedRealMediaId;
            }

            public void setRelatedRealMediaId(String relatedRealMediaId) {
                this.relatedRealMediaId = relatedRealMediaId;
            }

            public String getReleaseTimeStamp() {
                return releaseTimeStamp;
            }

            public void setReleaseTimeStamp(String releaseTimeStamp) {
                this.releaseTimeStamp = releaseTimeStamp;
            }

            public long getCreateTimeStamp() {
                return createTimeStamp;
            }

            public void setCreateTimeStamp(long createTimeStamp) {
                this.createTimeStamp = createTimeStamp;
            }

            public int getUpCount() {
                return upCount;
            }

            public void setUpCount(int upCount) {
                this.upCount = upCount;
            }

            public String getMediaId() {
                return mediaId;
            }

            public void setMediaId(String mediaId) {
                this.mediaId = mediaId;
            }

            public String getContent() {
                return content;
            }

            public void setContent(String content) {
                this.content = content;
            }

            public String getIsAuthor() {
                return isAuthor;
            }

            public void setIsAuthor(String isAuthor) {
                this.isAuthor = isAuthor;
            }

            public String getRelatedType() {
                return relatedType;
            }

            public void setRelatedType(String relatedType) {
                this.relatedType = relatedType;
            }

            public String getToMediaId() {
                return toMediaId;
            }

            public void setToMediaId(String toMediaId) {
                this.toMediaId = toMediaId;
            }

            public String getCountryCode() {
                return countryCode;
            }

            public void setCountryCode(String countryCode) {
                this.countryCode = countryCode;
            }

            public String getCountryName() {
                return countryName;
            }

            public void setCountryName(String countryName) {
                this.countryName = countryName;
            }

            public String getIsSelected() {
                return isSelected;
            }

            public void setIsSelected(String isSelected) {
                this.isSelected = isSelected;
            }

            public String getMediaIdentificationType() {
                return mediaIdentificationType;
            }

            public void setMediaIdentificationType(String mediaIdentificationType) {
                this.mediaIdentificationType = mediaIdentificationType;
            }


            public boolean isNoClick() {
                if(auditStatus==null||StringUtil.setStrText(auditStatus).equals(Constants.AuditStatus_PASS)){
                    return false;
                }else{
                    return true;
                }
            }


            public String getId() {
                return id;
            }

            public void setId(String id) {
                this.id = id;
            }

            public String getContentType() {
                return contentType;
            }

            public void setContentType(String contentType) {
                this.contentType = contentType;
            }

            public String getPgcId() {
                return pgcId;
            }

            public void setPgcId(String pgcId) {
                this.pgcId = pgcId;
            }

            public String getMediaName() {
                return mediaName;
            }

            public void setMediaName(String mediaName) {
                this.mediaName = mediaName;
            }

            public String getRelatedMediaId() {
                return relatedMediaId;
            }

            public void setRelatedMediaId(String relatedMediaId) {
                this.relatedMediaId = relatedMediaId;
            }

            public String getDocType() {
                return docType;
            }

            public void setDocType(String docType) {
                this.docType = docType;
            }

            public String getRealMediaId() {
                return realMediaId;
            }

            public void setRealMediaId(String realMediaId) {
                this.realMediaId = realMediaId;
            }

            public String getToMediaName() {
                return toMediaName;
            }

            public void setToMediaName(String toMediaName) {
                this.toMediaName = toMediaName;
            }

            public String getMediaType() {
                return mediaType;
            }

            public void setMediaType(String mediaType) {
                this.mediaType = mediaType;
            }

            public String getRelatedCover() {
                return relatedCover;
            }

            public void setRelatedCover(String relatedCover) {
                this.relatedCover = relatedCover;
            }

            public String getToContent() {
                return toContent;
            }

            public void setToContent(String toContent) {
                this.toContent = toContent;
            }

            public String getRelatedId() {
                return relatedId;
            }

            public void setRelatedId(String relatedId) {
                this.relatedId = relatedId;
            }

            public String getToPgcId() {
                return toPgcId;
            }

            public void setToPgcId(String toPgcId) {
                this.toPgcId = toPgcId;
            }

            public String getMediaIcon() {
                return mediaIcon;
            }

            public void setMediaIcon(String mediaIcon) {
                this.mediaIcon = mediaIcon;
            }

            public String getCreateTime() {
                return createTime;
            }

            public void setCreateTime(String createTime) {
                this.createTime = createTime;
            }

            public String getToMediaIcon() {
                return toMediaIcon;
            }

            public void setToMediaIcon(String toMediaIcon) {
                this.toMediaIcon = toMediaIcon;
            }

            public String getCommentId() {
                return commentId;
            }

            public void setCommentId(String commentId) {
                this.commentId = commentId;
            }

            public String getRelatedTitle() {
                return relatedTitle;
            }

            public void setRelatedTitle(String relatedTitle) {
                this.relatedTitle = relatedTitle;
            }

            public String getRelatedMediaType() {
                return relatedMediaType;
            }

            public void setRelatedMediaType(String relatedMediaType) {
                this.relatedMediaType = relatedMediaType;
            }

            public String getToRealMediaId() {
                return toRealMediaId;
            }

            public void setToRealMediaId(String toRealMediaId) {
                this.toRealMediaId = toRealMediaId;
            }

            public String getReplyId() {
                return replyId;
            }

            public void setReplyId(String replyId) {
                this.replyId = replyId;
            }

            public String getParentId() {
                return parentId;
            }

            public void setParentId(String parentId) {
                this.parentId = parentId;
            }

            public boolean isUp() {
                return isUp;
            }

            public void setUp(boolean up) {
                isUp = up;
            }

            public String getToMediaIsAuthor() {
                return toMediaIsAuthor;
            }

            public void setToMediaIsAuthor(String toMediaIsAuthor) {
                this.toMediaIsAuthor = toMediaIsAuthor;
            }

            public int getMediaIsIdentification() {
                return mediaIsIdentification;
            }

            public void setMediaIsIdentification(int mediaIsIdentification) {
                this.mediaIsIdentification = mediaIsIdentification;
            }

            public int getToMediaIsIdentification() {
                return toMediaIsIdentification;
            }

            public void setToMediaIsIdentification(int toMediaIsIdentification) {
                this.toMediaIsIdentification = toMediaIsIdentification;
            }
        }
    }
}
