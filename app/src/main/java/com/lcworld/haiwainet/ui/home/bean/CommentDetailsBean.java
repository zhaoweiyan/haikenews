package com.lcworld.haiwainet.ui.home.bean;

import java.util.List;

public class CommentDetailsBean {
    /**
     * code : 200
     * message : ok
     * data : [{"country":"中国","releaseTime":"2019-01-01 01:01:01","relatedPgcId":"1","relatedRealMediaId":"1","mediaId":"101","content":"这是一个对图文的评论，这是一个作者的评论","isAuthor":"1","relatedType":"CT001","countryCode":"86","isSelected":"0","mediaIdentificationType":"1","id":"1","contentType":"CT010","pgcId":"1","mediaName":"pgc媒体号1","relatedMediaId":"101","docType":"comment","realMediaId":"1","mediaType":"pgc","relatedCover":"https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG","relatedId":"1","mediaIcon":"https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG","createTime":"2019-01-01 01:01:01","relatedTitle":"文章的标题","relatedMediaType":"pgc"},{"country":"中国","releaseTime":"2019-01-01 01:01:01","relatedMediaId":"101","docType":"comment","relatedRealMediaId":"1","realMediaId":"101","mediaType":"ugc","relatedCover":"https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG","mediaId":"101","content":"这是一个对图文的评论，这是一个精选的评论","isAuthor":"0","relatedId":"1","mediaIcon":"https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG","relatedType":"CT001","createTime":"2019-01-01 01:01:01","countryCode":"86","isSelected":"1","id":"2","contentType":"CT010","mediaName":"ugc媒体号101","relatedTitle":"文章的标题","relatedMediaType":"ugc"},{"country":"中国","releaseTime":"2019-01-01 01:01:01","relatedMediaId":"101","docType":"comment","relatedRealMediaId":"1","realMediaId":"101","mediaType":"ugc","relatedCover":"https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG","mediaId":"101","content":"这是一个对图文的评论，这是一个普通的评论","isAuthor":"0","relatedId":"1","mediaIcon":"https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG","relatedType":"CT001","createTime":"2019-01-01 01:01:01","countryCode":"86","isSelected":"0","id":"3","contentType":"CT010","mediaName":"ugc媒体号101","relatedTitle":"文章的标题","relatedMediaType":"ugc"}]
     * meta : {"total":3,"size":10,"pages":1,"current":1}
     */

    private int code;
    private String message;
    private MetaBean meta;
    private List<DataBean> data;

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public MetaBean getMeta() {
        return meta;
    }

    public void setMeta(MetaBean meta) {
        this.meta = meta;
    }

    public List<DataBean> getData() {
        return data;
    }

    public void setData(List<DataBean> data) {
        this.data = data;
    }

    public static class MetaBean {
        /**
         * total : 3
         * size : 10
         * pages : 1
         * current : 1
         */

        private int total;
        private int size;
        private int pages;
        private int current;

        public int getTotal() {
            return total;
        }

        public void setTotal(int total) {
            this.total = total;
        }

        public int getSize() {
            return size;
        }

        public void setSize(int size) {
            this.size = size;
        }

        public int getPages() {
            return pages;
        }

        public void setPages(int pages) {
            this.pages = pages;
        }

        public int getCurrent() {
            return current;
        }

        public void setCurrent(int current) {
            this.current = current;
        }
    }

    public static class DataBean {
        /**
         * country : 中国
         * releaseTime : 2019-01-01 01:01:01
         * relatedPgcId : 1
         * relatedRealMediaId : 1
         * mediaId : 101
         * content : 这是一个对图文的评论，这是一个作者的评论
         * isAuthor : 1
         * relatedType : CT001
         * countryCode : 86
         * isSelected : 0
         * mediaIdentificationType : 1
         * id : 1
         * contentType : CT010
         * pgcId : 1
         * mediaName : pgc媒体号1
         * relatedMediaId : 101
         * docType : comment
         * realMediaId : 1
         * mediaType : pgc
         * relatedCover : https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG
         * relatedId : 1
         * mediaIcon : https://ss1.baidu.com/6ONXsjip0QIZ8tyhnq/it/u=1339465291,3245803244&fm=58&w=121&h=140&img.PNG
         * createTime : 2019-01-01 01:01:01
         * relatedTitle : 文章的标题
         * relatedMediaType : pgc
         */

        private String country;
        private String releaseTime;
        private String relatedPgcId;
        private String relatedRealMediaId;
        private int upCount;
        private String mediaId;
        private String content;
        private String isAuthor;
        private String relatedType;
        private String countryCode;
        private String isSelected;
        private String mediaIdentificationType;
        private String id;
        private String contentType;
        private String pgcId;
        private String mediaName;
        private String relatedMediaId;
        private String docType;
        private String realMediaId;
        private String mediaType;
        private String relatedCover;
        private String relatedId;
        private String mediaIcon;
        private String createTime;
        private String relatedTitle;
        private String relatedMediaType;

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

        public String getMediaIdentificationType() {
            return mediaIdentificationType;
        }

        public void setMediaIdentificationType(String mediaIdentificationType) {
            this.mediaIdentificationType = mediaIdentificationType;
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
    }
}
