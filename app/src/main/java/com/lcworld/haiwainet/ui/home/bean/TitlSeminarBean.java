package com.lcworld.haiwainet.ui.home.bean;

import com.lcworld.haiwainet.cache.bean.NewsBean;

import java.util.List;

/**
 * 首页新闻标题列表 实体类
 */

public class TitlSeminarBean {
        /**
         * siteId : null
         * status : 1
         * createTime : 1511260394000
         * lastModifyTime : 1511406838000
         * specialId : 9
         * specialName : 专题一
         * keywords :
         * summary :
         * logo : null
         * auditStatus : null
         * creator : null
         * cmsSpecialContents : [{"siteId":1,"status":1,"createTime":1510936073000,"lastModifyTime":1510936075000,"specialContentId":1,"specialId":9,"columnTitle":"自定义栏目标题一","relatedCategoryId":"2","sort":0,"cmsContentList":[{"siteId":1,"status":1,"createTime":1510903068000,"lastModifyTime":1510903071000,"contentId":1,"content":"新闻内容------test-----","author":"hewei","title":"新闻标题---十九大成功","shortTitle":"新闻标题test","tagIds":null,"contentTypeId":{"siteId":null,"status":1,"createTime":1510741484000,"lastModifyTime":null,"contentTypeId":2,"contentTypeName":"图文"},"linkUrl":"http://www.baidu.com","keywordIds":"十九大","description":"胜利召开","editor":null,"releaseTime":1511248663000,"priority":1,"attachmentIds":null,"thumbIds":null,"longitude":null,"latitude":null,"top":1,"releaseTimeStr":"2017-11-21 15:17:43","rangeNowTimeStr":"1天前"}]},{"siteId":1,"status":1,"createTime":1510572090000,"lastModifyTime":1510572092000,"specialContentId":2,"specialId":9,"columnTitle":"自定义栏目标题二","relatedCategoryId":"6","sort":0,"cmsContentList":[{"siteId":1,"status":1,"createTime":1511266895000,"lastModifyTime":1511266899000,"contentId":2,"content":"国家队进球了","author":"kongkenan","title":"世界杯","shortTitle":"新闻标题test","tagIds":null,"contentTypeId":{"siteId":null,"status":1,"createTime":1510741484000,"lastModifyTime":null,"contentTypeId":2,"contentTypeName":"图文"},"linkUrl":"http://www.zhiboba.com","keywordIds":"世界杯","description":"开打啦","editor":null,"releaseTime":1511266889000,"priority":1,"attachmentIds":null,"thumbIds":null,"longitude":null,"latitude":null,"top":1,"releaseTimeStr":"2017-11-21 20:21:29","rangeNowTimeStr":"1天前"}]}]
         */

        private Object siteId;
        private int status;
        private long createTime;
        private long lastModifyTime;
        private String specialId;
        private String specialName;
        private String keywords;
        private String summary;
        private Object logo;
        private Object auditStatus;
        private Object creator;
        private List<NewsBean> cmsSpecialContents;

        public Object getSiteId() {
            return siteId;
        }

        public void setSiteId(Object siteId) {
            this.siteId = siteId;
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

        public long getLastModifyTime() {
            return lastModifyTime;
        }

        public void setLastModifyTime(long lastModifyTime) {
            this.lastModifyTime = lastModifyTime;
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

        public String getKeywords() {
            return keywords;
        }

        public void setKeywords(String keywords) {
            this.keywords = keywords;
        }

        public String getSummary() {
            return summary;
        }

        public void setSummary(String summary) {
            this.summary = summary;
        }

        public Object getLogo() {
            return logo;
        }

        public void setLogo(Object logo) {
            this.logo = logo;
        }

        public Object getAuditStatus() {
            return auditStatus;
        }

        public void setAuditStatus(Object auditStatus) {
            this.auditStatus = auditStatus;
        }

        public Object getCreator() {
            return creator;
        }

        public void setCreator(Object creator) {
            this.creator = creator;
        }

        public List<NewsBean> getCmsSpecialContents() {
            return cmsSpecialContents;
        }

        public void setCmsSpecialContents(List<NewsBean> cmsSpecialContents) {
            this.cmsSpecialContents = cmsSpecialContents;
        }

    }

