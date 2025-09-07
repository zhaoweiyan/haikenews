package com.lcworld.haiwainet.ui.home.bean;

import java.util.List;

/**
 * Created by Lenovo on 2017/11/23.
 */

public class SemiColumnBean {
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
         * cmsSpecialContents : [{"siteId":1,"status":1,"createTime":1510936073000,"lastModifyTime":1510936075000,"specialContentId":1,"specialId":9,"columnTitle":"自定义栏目标题一","relatedCategoryId":"2","sort":0,"cmsContentList":null},{"siteId":1,"status":1,"createTime":1510572090000,"lastModifyTime":1510572092000,"specialContentId":2,"specialId":9,"columnTitle":"自定义栏目标题二","relatedCategoryId":"6","sort":0,"cmsContentList":null}]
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
        private List<CmsSpecialContentsBean> cmsSpecialContents;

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

        public List<CmsSpecialContentsBean> getCmsSpecialContents() {
            return cmsSpecialContents;
        }

        public void setCmsSpecialContents(List<CmsSpecialContentsBean> cmsSpecialContents) {
            this.cmsSpecialContents = cmsSpecialContents;
        }

        public static class CmsSpecialContentsBean {
            /**
             * siteId : 1
             * status : 1
             * createTime : 1510936073000
             * lastModifyTime : 1510936075000
             * specialContentId : 1
             * specialId : 9
             * columnTitle : 自定义栏目标题一
             * relatedCategoryId : 2
             * sort : 0
             * cmsContentList : null
             */

            private int siteId;
            private int status;
            private long createTime;
            private long lastModifyTime;
            private int specialContentId;
            private int specialId;
            private String columnTitle;
            private String relatedCategoryId;
            private int sort;
            private Object cmsContentList;

            public int getSiteId() {
                return siteId;
            }

            public void setSiteId(int siteId) {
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

            public int getSpecialContentId() {
                return specialContentId;
            }

            public void setSpecialContentId(int specialContentId) {
                this.specialContentId = specialContentId;
            }

            public int getSpecialId() {
                return specialId;
            }

            public void setSpecialId(int specialId) {
                this.specialId = specialId;
            }

            public String getColumnTitle() {
                return columnTitle;
            }

            public void setColumnTitle(String columnTitle) {
                this.columnTitle = columnTitle;
            }

            public String getRelatedCategoryId() {
                return relatedCategoryId;
            }

            public void setRelatedCategoryId(String relatedCategoryId) {
                this.relatedCategoryId = relatedCategoryId;
            }

            public int getSort() {
                return sort;
            }

            public void setSort(int sort) {
                this.sort = sort;
            }

            public Object getCmsContentList() {
                return cmsContentList;
            }

            public void setCmsContentList(Object cmsContentList) {
                this.cmsContentList = cmsContentList;
            }
        }
    }

