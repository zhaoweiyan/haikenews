package com.lcworld.haiwainet.ui.home.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

import java.util.List;

public class FirstTimeFigureBean extends BaseResponse {

    /**
     * code : 200
     * message : null
     * data : [{"id":6,"advertCode":"6","advertName":"第一时间, 无数量限制, 展示最近1小时的内容","advertDesc":"第一时间, 无数量限制, 展示最近1小时的内容","productCode":"PRD001","advertLimitCount":20,"advertOpen":"2","showHeight":200,"showWidth":300,"img":"http://192.168.11.206/image/2019/11/12/1bcf6c54-1973-4b1a-ba52-19f88cc0841a.jpg","forward":"1","status":"1","duration":null}]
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
         * id : 6
         * advertCode : 6
         * advertName : 第一时间, 无数量限制, 展示最近1小时的内容
         * advertDesc : 第一时间, 无数量限制, 展示最近1小时的内容
         * productCode : PRD001
         * advertLimitCount : 20
         * advertOpen : 2
         * showHeight : 200
         * showWidth : 300
         * img : http://192.168.11.206/image/2019/11/12/1bcf6c54-1973-4b1a-ba52-19f88cc0841a.jpg
         * forward : 1
         * status : 1
         * duration : null
         */

        private int id;
        private String advertCode;
        private String advertName;
        private String advertDesc;
        private String productCode;
        private int advertLimitCount;
        private String advertOpen;
        private int showHeight;
        private int showWidth;
        private String img;
        private String forward;
        private String duration;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getAdvertCode() {
            return advertCode;
        }

        public void setAdvertCode(String advertCode) {
            this.advertCode = advertCode;
        }

        public String getAdvertName() {
            return advertName;
        }

        public void setAdvertName(String advertName) {
            this.advertName = advertName;
        }

        public String getAdvertDesc() {
            return advertDesc;
        }

        public void setAdvertDesc(String advertDesc) {
            this.advertDesc = advertDesc;
        }

        public String getProductCode() {
            return productCode;
        }

        public void setProductCode(String productCode) {
            this.productCode = productCode;
        }

        public int getAdvertLimitCount() {
            return advertLimitCount;
        }

        public void setAdvertLimitCount(int advertLimitCount) {
            this.advertLimitCount = advertLimitCount;
        }

        public String getAdvertOpen() {
            return advertOpen;
        }

        public void setAdvertOpen(String advertOpen) {
            this.advertOpen = advertOpen;
        }

        public int getShowHeight() {
            return showHeight;
        }

        public void setShowHeight(int showHeight) {
            this.showHeight = showHeight;
        }

        public int getShowWidth() {
            return showWidth;
        }

        public void setShowWidth(int showWidth) {
            this.showWidth = showWidth;
        }

        public String getImg() {
            return img;
        }

        public void setImg(String img) {
            this.img = img;
        }

        public String getForward() {
            return forward;
        }

        public void setForward(String forward) {
            this.forward = forward;
        }

        public String getDuration() {
            return duration;
        }

        public void setDuration(String duration) {
            this.duration = duration;
        }
    }
}
