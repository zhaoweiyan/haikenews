package com.lcworld.haiwainet.ui.mine.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

/**
 * Created by Administrator on 2017/11/14 0014.
 */

public class CoupleBackResponse extends BaseResponse {

    /**
     * status : 200
     * message : success
     * data : {"siteId":null,"status":null,"createTime":null,"lastModifyTime":null,"fbId":3,"phone":"15801602859","content":"1","image":null,"video":null,"memberId":null,"id":3}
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
         * siteId : null
         * status : null
         * createTime : null
         * lastModifyTime : null
         * fbId : 3
         * phone : 15801602859
         * content : 1
         * image : null
         * video : null
         * memberId : null
         * id : 3
         */

        private Object siteId;
        private Object status;
        private Object createTime;
        private Object lastModifyTime;
        private int fbId;
        private String phone;
        private String content;
        private Object image;
        private Object video;
        private Object memberId;
        private int id;

        public Object getSiteId() {
            return siteId;
        }

        public void setSiteId(Object siteId) {
            this.siteId = siteId;
        }

        public Object getStatus() {
            return status;
        }

        public void setStatus(Object status) {
            this.status = status;
        }

        public Object getCreateTime() {
            return createTime;
        }

        public void setCreateTime(Object createTime) {
            this.createTime = createTime;
        }

        public Object getLastModifyTime() {
            return lastModifyTime;
        }

        public void setLastModifyTime(Object lastModifyTime) {
            this.lastModifyTime = lastModifyTime;
        }

        public int getFbId() {
            return fbId;
        }

        public void setFbId(int fbId) {
            this.fbId = fbId;
        }

        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public Object getImage() {
            return image;
        }

        public void setImage(Object image) {
            this.image = image;
        }

        public Object getVideo() {
            return video;
        }

        public void setVideo(Object video) {
            this.video = video;
        }

        public Object getMemberId() {
            return memberId;
        }

        public void setMemberId(Object memberId) {
            this.memberId = memberId;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }
    }
}
