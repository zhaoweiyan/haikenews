package com.lcworld.haiwainet.ui.home.bean;

import java.io.Serializable;

public class EventInfoBean implements Serializable {
    private String id;
    private String type;
    private String title;
    private String sourceName;
    private String description;
    private String priority;
    private String showType;
    private String startTime;
    private String endTime;
    private String trackPathUrl;
    private Location startLocation;
    private Location endLocation;
    private String careStatus;
    private String videoPlayCount;
    private String videoLength;
    private String imgClickCount;
    private String commentCount;
    private String likeCount;
    private boolean watch;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSourceName() {
        return sourceName;
    }

    public void setSourceName(String sourceName) {
        this.sourceName = sourceName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getShowType() {
        return showType;
    }

    public void setShowType(String showType) {
        this.showType = showType;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public String getTrackPathUrl() {
        return trackPathUrl;
    }

    public void setTrackPathUrl(String trackPathUrl) {
        this.trackPathUrl = trackPathUrl;
    }

    public Location getStartLocation() {
        return startLocation;
    }

    public void setStartLocation(Location startLocation) {
        this.startLocation = startLocation;
    }

    public Location getEndLocation() {
        return endLocation;
    }

    public void setEndLocation(Location endLocation) {
        this.endLocation = endLocation;
    }

    public String getCareStatus() {
        return careStatus;
    }

    public void setCareStatus(String careStatus) {
        this.careStatus = careStatus;
    }

    public String getVideoPlayCount() {
        return videoPlayCount;
    }

    public void setVideoPlayCount(String videoPlayCount) {
        this.videoPlayCount = videoPlayCount;
    }

    public String getVideoLength() {
        return videoLength;
    }

    public void setVideoLength(String videoLength) {
        this.videoLength = videoLength;
    }

    public String getImgClickCount() {
        return imgClickCount;
    }

    public void setImgClickCount(String imgClickCount) {
        this.imgClickCount = imgClickCount;
    }

    public String getCommentCount() {
        return commentCount;
    }

    public void setCommentCount(String commentCount) {
        this.commentCount = commentCount;
    }

    public String getLikeCount() {
        return likeCount;
    }

    public void setLikeCount(String likeCount) {
        this.likeCount = likeCount;
    }

    public boolean isWatch() {
        return watch;
    }

    public void setWatch(boolean watch) {
        this.watch = watch;
    }

    public class Location implements Serializable {
        private String lon;
        private String lat;

        public String getLon() {
            return lon;
        }

        public void setLon(String lon) {
            this.lon = lon;
        }

        public String getLat() {
            return lat;
        }

        public void setLat(String lat) {
            this.lat = lat;
        }
    }
}
