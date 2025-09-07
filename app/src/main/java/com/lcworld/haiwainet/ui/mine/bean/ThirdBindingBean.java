package com.lcworld.haiwainet.ui.mine.bean;

import com.google.gson.annotations.SerializedName;
import com.lcworld.haiwainet.framework.network.BaseResponse;

public class ThirdBindingBean extends BaseResponse {

    private DataBean data;


    public DataBean getData() {
        return data;
    }

    public void setData(DataBean data) {
        this.data = data;
    }

    public static class DataBean {
        /**
         * authorizationId : 25078
         * openId : 6991F025E2AC12A032B4E27BF840F074
         * unionId :
         * mediaId : 147876
         * loginType : login-003
         * createTime : null
         * updateTime : null
         * phone : null
         */

        private int authorizationId;
        private String openId;
        private String unionId;
        private int mediaId;
        private String loginType;
        private String createTime;
        private String updateTime;
        private String phone;

        public int getAuthorizationId() {
            return authorizationId;
        }

        public void setAuthorizationId(int authorizationId) {
            this.authorizationId = authorizationId;
        }

        public String getOpenId() {
            return openId;
        }

        public void setOpenId(String openId) {
            this.openId = openId;
        }

        public String getUnionId() {
            return unionId;
        }

        public void setUnionId(String unionId) {
            this.unionId = unionId;
        }

        public int getMediaId() {
            return mediaId;
        }

        public void setMediaId(int mediaId) {
            this.mediaId = mediaId;
        }

        public String getLoginType() {
            return loginType;
        }

        public void setLoginType(String loginType) {
            this.loginType = loginType;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public String getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
        }

        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        @Override
        public String toString() {
            return "DataBean{" +
                    "authorizationId=" + authorizationId +
                    ", openId='" + openId + '\'' +
                    ", unionId='" + unionId + '\'' +
                    ", mediaId=" + mediaId +
                    ", loginType='" + loginType + '\'' +
                    ", createTime='" + createTime + '\'' +
                    ", updateTime='" + updateTime + '\'' +
                    ", phone='" + phone + '\'' +
                    '}';
        }
    }

    @Override
    public String toString() {
        return "ThirdBindingBean{" +
                "data=" + data +
                '}';
    }
}
