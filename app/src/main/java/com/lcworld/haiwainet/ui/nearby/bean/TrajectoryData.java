package com.lcworld.haiwainet.ui.nearby.bean;

import com.lcworld.haiwainet.cache.bean.NewsBean;
import com.lcworld.haiwainet.ui.mine.bean.DynamicBean;

import java.io.Serializable;
import java.util.List;

public class TrajectoryData implements Serializable {
    private long eventId;
    private String title;
    private String description;
    private String thumbUrls;
    private int priority;
    private int weight;
    private long startTime;
    private long endTime;
    private String startLocation;
    private String endLocation;
    private double longitude;
    private double latitude;
    private String trackPathUrl;
    private List<Points> contentPoints;
    private List<NewsBean> contents;
    private List<DynamicBean> topics;
    private int topicNum;
    private int duration;
    private int collectionStatus;
    private String summary;
    private String posts;
    private int level;

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public void setEventId(long eventId) {
        this.eventId = eventId;
    }

    public long getEventId() {
        return eventId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setThumbUrls(String thumbUrls) {
        this.thumbUrls = thumbUrls;
    }

    public String getThumbUrls() {
        return thumbUrls;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public int getPriority() {
        return priority;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public int getWeight() {
        return weight;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public long getStartTime() {
        return startTime;
    }

    public void setEndTime(long endTime) {
        this.endTime = endTime;
    }

    public long getEndTime() {
        return endTime;
    }

    public void setStartLocation(String startLocation) {
        this.startLocation = startLocation;
    }

    public String getStartLocation() {
        return startLocation;
    }

    public void setEndLocation(String endLocation) {
        this.endLocation = endLocation;
    }

    public String getEndLocation() {
        return endLocation;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setTrackPathUrl(String trackPathUrl) {
        this.trackPathUrl = trackPathUrl;
    }

    public String getTrackPathUrl() {
        return trackPathUrl;
    }

    public void setContentPoints(List<Points> contentPoints) {
        this.contentPoints = contentPoints;
    }

    public List<Points> getContentPoints() {
        return contentPoints;
    }

    public void setContents(List<NewsBean> contents) {
        this.contents = contents;
    }

    public List<NewsBean> getContents() {
        return contents;
    }

    public void setTopics(List<DynamicBean> topics) {
        this.topics = topics;
    }

    public List<DynamicBean> getTopics() {
        return topics;
    }

    public void setTopicNum(int topicNum) {
        this.topicNum = topicNum;
    }

    public int getTopicNum() {
        return topicNum;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public int getDuration() {
        return duration;
    }

    public int getCollectionStatus() {
        return collectionStatus;
    }

    public void setCollectionStatus(int collectionStatus) {
        this.collectionStatus = collectionStatus;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getPosts() {
        return posts;
    }

    public void setPosts(String posts) {
        this.posts = posts;
    }
}
