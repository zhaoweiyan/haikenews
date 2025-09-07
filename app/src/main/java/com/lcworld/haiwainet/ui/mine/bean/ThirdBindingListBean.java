package com.lcworld.haiwainet.ui.mine.bean;

import com.google.gson.annotations.SerializedName;
import com.lcworld.haiwainet.framework.network.BaseResponse;

import java.util.List;

public class ThirdBindingListBean extends BaseResponse {

    /**
     * code : 200
     * data : [{"authorizationId":25076,"openId":"7490452773","unionId":"","mediaId":147876,"loginType":"login-004","createTime":1610519149000,"updateTime":1610519149000,"phone":null},{"authorizationId":25078,"openId":"6991F025E2AC12A032B4E27BF840F074","unionId":"","mediaId":147876,"loginType":"login-003","createTime":null,"updateTime":null,"phone":null}]
     */

    private List<DataBean> data;


    public List<DataBean> getData() {
        return data;
    }

    public void setData(List<DataBean> data) {
        this.data = data;
    }

    public static class DataBean {
        /**
         * authorizationId : 25076
         * openId : 7490452773
         * unionId :
         * mediaId : 147876
         * loginType : login-004
         * createTime : 1610519149000
         * updateTime : 1610519149000
         * phone : null
         */

        private int authorizationId;
        private String openId;
        private String unionId;
        private int mediaId;
        private String loginType;
        private long createTime;
        private long updateTime;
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

        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }
    }
}
