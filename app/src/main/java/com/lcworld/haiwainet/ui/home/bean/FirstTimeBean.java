package com.lcworld.haiwainet.ui.home.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

import java.io.Serializable;
import java.util.List;

public class FirstTimeBean extends BaseResponse  implements Serializable {

    /**
     * code : 200
     * data : [{"messageId":1194084671159050200,"mediaId":null,"userId":"0","pgcId":"0","mediaType":null,"mediaAvatar":null,"mediaName":null,"toUserId":null,"toMediaType":null,"toParty":"all","toTag":null,"title":"新闻推送","contentType":"CT001","content":"第一时间第一时间推送信息内容文本推送信息内容文本推送信息内容文本推送信息内容文本推送信息内容文本推送信息内容文本推送信息内容文本","messageType":3,"contentCode":"E_1151132399632032170","sendType":"1","sendTime":"11-12 10:49","linkUrl":null,"material_Url":"http://192.168.11.206/image/2019/11/11/ae220a51-c052-437c-860f-a5a081ecfc4f.png","materialType":"1","showType":"1","isRead":"n","status":1},{"messageId":1194084477810024400,"mediaId":null,"userId":"0","pgcId":"0","mediaType":null,"mediaAvatar":null,"mediaName":null,"toUserId":null,"toMediaType":null,"toParty":"all","toTag":null,"title":"第一时间推送","contentType":"CT001","content":"第一时间第一时间推送信息内容文本推送信息内容文本推送信息内容文本推送信息内容文本推送信息内容文本推送信息内容文本推送信息内容文本","messageType":3,"contentCode":"E_1151132399632032171","sendType":"1","sendTime":"11-12 10:48","linkUrl":null,"material_Url":"http://192.168.11.206/image/2019/11/11/ae220a51-c052-437c-860f-a5a081ecfc4f.png","materialType":"1","showType":"1","isRead":"n","status":1},{"messageId":1194084086003310600,"mediaId":null,"userId":"0","pgcId":"0","mediaType":null,"mediaAvatar":null,"mediaName":null,"toUserId":null,"toMediaType":null,"toParty":"all","toTag":null,"title":"推送信息消息记录","contentType":"CT001","content":"推送信息内容文本推送信息内容文本推送信息内容文本推送信息内容文本推送信息内容文本推送信息内容文本推送信息内容文本","messageType":3,"contentCode":"E_1151132399632032172","sendType":"1","sendTime":"11-12 10:46","linkUrl":null,"material_Url":"http://192.168.11.206/image/2019/11/11/ae220a51-c052-437c-860f-a5a081ecfc4f.png","materialType":"1","showType":null,"isRead":"n","status":1},{"messageId":1194081219527876600,"mediaId":null,"userId":"0","pgcId":"0","mediaType":null,"mediaAvatar":null,"mediaName":null,"toUserId":null,"toMediaType":null,"toParty":"all","toTag":null,"title":"推送信息消息记录","contentType":"CT001","content":"推送信息内容文本推送信息内容文本推送信息内容文本推送信息内容文本推送信息内容文本推送信息内容文本推送信息内容文本","messageType":3,"contentCode":"E_1151132399632032172","sendType":"1","sendTime":"11-12 10:35","linkUrl":null,"material_Url":"http://192.168.11.206/image/2019/11/11/ae220a51-c052-437c-860f-a5a081ecfc4f.png","materialType":"1","showType":null,"isRead":"n","status":1}]
     */

    private List<DataBean> data;

    public List<DataBean> getData() {
        return data;
    }

    public void setData(List<DataBean> data) {
        this.data = data;
    }

    public static class DataBean  implements Serializable {
        /**
         * messageId : 1194084671159050200
         * mediaId : null
         * userId : 0
         * pgcId : 0
         * mediaType : null
         * mediaAvatar : null
         * mediaName : null
         * toUserId : null
         * toMediaType : null
         * toParty : all
         * toTag : null
         * title : 新闻推送
         * contentType : CT001
         * content : 第一时间第一时间推送信息内容文本推送信息内容文本推送信息内容文本推送信息内容文本推送信息内容文本推送信息内容文本推送信息内容文本
         * messageType : 3
         * contentCode : E_1151132399632032170
         * sendType : 1
         * sendTime : 11-12 10:49
         * linkUrl : null
         * material_Url : http://192.168.11.206/image/2019/11/11/ae220a51-c052-437c-860f-a5a081ecfc4f.png
         * materialType : 1
         * showType : 1
         * isRead : n
         * status : 1
         */

        private long messageId;
        private String mediaId;
        private String userId;
        private String pgcId;
        private String mediaType;
        private String mediaAvatar;
        private String mediaName;
        private String toUserId;
        private String toMediaId;
        private String toPgcId;
        private String toMediaType;
        private String toParty;
        private String toTag;
        private String title;
        private String contentType;
        private String content;
        private int messageType;
        private String contentCode;
        private String sendType;
        private long sendTime;
        private long releaseTime;
        private String linkUrl;
        private String material_Url;
        private String materialType;
        private String showType;
        private String isRead;
        private int isPrimary;
        private String isH5;
        private String shareUrl;
        private String originName;
        private String posterUrl;
        private boolean isUp;

        public String getShareUrl() {
            return shareUrl;
        }

        public void setShareUrl(String shareUrl) {
            this.shareUrl = shareUrl;
        }

        public String getIsH5() {
            return isH5;
        }

        public void setIsH5(String isH5) {
            this.isH5 = isH5;
        }

        public long getMessageId() {
            return messageId;
        }

        public void setMessageId(long messageId) {
            this.messageId = messageId;
        }

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
        }

        public String getUserId() {
            return userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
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

        public String getMediaAvatar() {
            return mediaAvatar;
        }

        public void setMediaAvatar(String mediaAvatar) {
            this.mediaAvatar = mediaAvatar;
        }

        public String getMediaName() {
            return mediaName;
        }

        public void setMediaName(String mediaName) {
            this.mediaName = mediaName;
        }

        public String getToUserId() {
            return toUserId;
        }

        public void setToUserId(String toUserId) {
            this.toUserId = toUserId;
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

        public String getToParty() {
            return toParty;
        }

        public void setToParty(String toParty) {
            this.toParty = toParty;
        }

        public String getToTag() {
            return toTag;
        }

        public void setToTag(String toTag) {
            this.toTag = toTag;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getContentType() {
            return contentType;
        }

        public void setContentType(String contentType) {
            this.contentType = contentType;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public int getMessageType() {
            return messageType;
        }

        public void setMessageType(int messageType) {
            this.messageType = messageType;
        }

        public String getContentCode() {
            return contentCode;
        }

        public void setContentCode(String contentCode) {
            this.contentCode = contentCode;
        }

        public String getSendType() {
            return sendType;
        }

        public void setSendType(String sendType) {
            this.sendType = sendType;
        }

        public long getSendTime() {
            return sendTime;
        }

        public void setSendTime(long sendTime) {
            this.sendTime = sendTime;
        }

        public long getReleaseTime() {
            return releaseTime;
        }

        public void setReleaseTime(long releaseTime) {
            this.releaseTime = releaseTime;
        }

        public String getLinkUrl() {
            return linkUrl;
        }

        public void setLinkUrl(String linkUrl) {
            this.linkUrl = linkUrl;
        }

        public String getMaterial_Url() {
            return material_Url;
        }

        public void setMaterial_Url(String material_Url) {
            this.material_Url = material_Url;
        }

        public String getMaterialType() {
            return materialType;
        }

        public void setMaterialType(String materialType) {
            this.materialType = materialType;
        }

        public String getShowType() {
            return showType;
        }

        public void setShowType(String showType) {
            this.showType = showType;
        }

        public String getIsRead() {
            return isRead;
        }

        public void setIsRead(String isRead) {
            this.isRead = isRead;
        }

        public int getIsPrimary() {
            return isPrimary;
        }

        public void setIsPrimary(int isPrimary) {
            this.isPrimary = isPrimary;
        }

        public String getOriginName() {
            return originName;
        }

        public void setOriginName(String originName) {
            this.originName = originName;
        }

        public String getPosterUrl() {
            return posterUrl;
        }

        public void setPosterUrl(String posterUrl) {
            this.posterUrl = posterUrl;
        }

        public boolean isUp() {
            return isUp;
        }

        public void setUp(boolean up) {
            isUp = up;
        }
    }
}
