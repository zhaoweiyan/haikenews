package com.lcworld.haiwainet.ui.attention.bean;

import java.io.Serializable;

/**
 * 描述 评论内容实体类
 */

public class CommentBean implements Serializable {

    private String id;
    private String content;
    private String comment_time;
    private String uid;
    private String media_id;
    private String icon;
    private String user_name;
    private ParentBean parent;
    private boolean mine;
    private String source_id;
    private int up_count;
    private boolean is_up;
    private int regist_type;
    private Boolean isZanComment = true;

    public Boolean getZanComment() {
        return isZanComment;
    }

    public void setZanComment(Boolean zanComment) {
        isZanComment = zanComment;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getComment_time() {
        return comment_time;
    }

    public void setComment_time(String comment_time) {
        this.comment_time = comment_time;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getMedia_id() {
        return media_id;
    }

    public void setMedia_id(String media_id) {
        this.media_id = media_id;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getUser_name() {
        return user_name;
    }

    public void setUser_name(String user_name) {
        this.user_name = user_name;
    }

    public ParentBean getParent() {
        return parent;
    }

    public void setParent(ParentBean parent) {
        this.parent = parent;
    }

    public boolean isMine() {
        return mine;
    }

    public void setMine(boolean mine) {
        this.mine = mine;
    }

    public String getSource_id() {
        return source_id;
    }

    public void setSource_id(String source_id) {
        this.source_id = source_id;
    }

    public int getUp_count() {
        return up_count;
    }

    public void setUp_count(int up_count) {
        this.up_count = up_count;
    }

    public boolean isIs_up() {
        return is_up;
    }

    public void setIs_up(boolean is_up) {
        this.is_up = is_up;
    }

    public int getRegist_type() {
        return regist_type;
    }

    public void setRegist_type(int regist_type) {
        this.regist_type = regist_type;
    }

    public static class ParentBean implements Serializable{
        /**
         * id : 1000000000
         * content : 评论内容
         * comment_time : 1541247574115
         * uid : null
         * media_id : 29
         * icon : http://hkstatic.botbrain.ai/img/20181013/153940063081488604.jpg
         * user_name : 搜狐新闻
         * parent : null
         * mine : null
         * source_id : 29
         */

        private String id;
        private String content;
        private String comment_time;
        private String uid;
        private int media_id;
        private String icon;
        private String user_name;
        private ParentBean parent;
        private String mine;
        private int source_id;
        private int regist_type;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public String getComment_time() {
            return comment_time;
        }

        public void setComment_time(String comment_time) {
            this.comment_time = comment_time;
        }

        public String getUid() {
            return uid;
        }

        public void setUid(String uid) {
            this.uid = uid;
        }

        public int getMedia_id() {
            return media_id;
        }

        public void setMedia_id(int media_id) {
            this.media_id = media_id;
        }

        public String getIcon() {
            return icon;
        }

        public void setIcon(String icon) {
            this.icon = icon;
        }

        public String getUser_name() {
            return user_name;
        }

        public void setUser_name(String user_name) {
            this.user_name = user_name;
        }

        public ParentBean getParent() {
            return parent;
        }

        public void setParent(ParentBean parent) {
            this.parent = parent;
        }

        public String getMine() {
            return mine;
        }

        public void setMine(String mine) {
            this.mine = mine;
        }

        public int getSource_id() {
            return source_id;
        }

        public void setSource_id(int source_id) {
            this.source_id = source_id;
        }

        public int getRegist_type() {
            return regist_type;
        }

        public void setRegist_type(int regist_type) {
            this.regist_type = regist_type;
        }
    }

    /****************************************************************/
    private String address;
    private int reply_num;
    private String sex;
    private String distance;
    private String latitude;
    private String longitude;
    private String type;
    private String concernType;
    private int topicType;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getConcernType() {
        return concernType;
    }

    public void setConcernType(String concernType) {
        this.concernType = concernType;
    }

    public int getTopicType() {
        return topicType;
    }

    public void setTopicType(int topicType) {
        this.topicType = topicType;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getDistance() {
        return distance;
    }

    public void setDistance(String distance) {
        this.distance = distance;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getReply_num() {
        return reply_num;
    }

    public void setReply_num(int reply_num) {
        this.reply_num = reply_num;
    }
/****************************************************************/
}
