package com.lcworld.haiwainet.ui.home.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

public class AppointmentBean extends BaseResponse {

    /**
     * code : 200
     * data : {"recordId":"15","mediaType":"ugc","mediaId":150242,"pgcId":null,"contentCode":"275","contentType":"CT017","noticeMethod":"sysMsg","reasonCode":"R_sub_CT017","createTime":1593399933545,"status":1}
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
         * recordId : 15
         * mediaType : ugc
         * mediaId : 150242
         * pgcId : null
         * contentCode : 275
         * contentType : CT017
         * noticeMethod : sysMsg
         * reasonCode : R_sub_CT017
         * createTime : 1593399933545
         * status : 1
         */

        private String recordId;
        private String mediaType;
        private int mediaId;
        private Object pgcId;
        private String contentCode;
        private String contentType;
        private String noticeMethod;
        private String reasonCode;
        private long createTime;
        private String status;

        public String getRecordId() {
            return recordId;
        }

        public void setRecordId(String recordId) {
            this.recordId = recordId;
        }

        public String getMediaType() {
            return mediaType;
        }

        public void setMediaType(String mediaType) {
            this.mediaType = mediaType;
        }

        public int getMediaId() {
            return mediaId;
        }

        public void setMediaId(int mediaId) {
            this.mediaId = mediaId;
        }

        public Object getPgcId() {
            return pgcId;
        }

        public void setPgcId(Object pgcId) {
            this.pgcId = pgcId;
        }

        public String getContentCode() {
            return contentCode;
        }

        public void setContentCode(String contentCode) {
            this.contentCode = contentCode;
        }

        public String getContentType() {
            return contentType;
        }

        public void setContentType(String contentType) {
            this.contentType = contentType;
        }

        public String getNoticeMethod() {
            return noticeMethod;
        }

        public void setNoticeMethod(String noticeMethod) {
            this.noticeMethod = noticeMethod;
        }

        public String getReasonCode() {
            return reasonCode;
        }

        public void setReasonCode(String reasonCode) {
            this.reasonCode = reasonCode;
        }

        public long getCreateTime() {
            return createTime;
        }

        public void setCreateTime(long createTime) {
            this.createTime = createTime;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }
    }
}
