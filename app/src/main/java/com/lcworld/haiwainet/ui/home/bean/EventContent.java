package com.lcworld.haiwainet.ui.home.bean;

import java.io.Serializable;

public class EventContent implements Serializable {
    private String description;
    private int duration;
    private String endLocation;
    private long endTime;
    private long eventId;
    private String startLocation;
    private long startTime;
    private String summary;
    private String thumbUrls;
    private String title;
    private String trackPathUrl;

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getEndLocation() {
        return endLocation;
    }

    public void setEndLocation(String endLocation) {
        this.endLocation = endLocation;
    }

    public long getEndTime() {
        return endTime;
    }

    public void setEndTime(long endTime) {
        this.endTime = endTime;
    }

    public long getEventId() {
        return eventId;
    }

    public void setEventId(long eventId) {
        this.eventId = eventId;
    }

    public String getStartLocation() {
        return startLocation;
    }

    public void setStartLocation(String startLocation) {
        this.startLocation = startLocation;
    }

    public long getStartTime() {
        return startTime;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getThumbUrls() {
        return thumbUrls;
    }

    public void setThumbUrls(String thumbUrls) {
        this.thumbUrls = thumbUrls;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTrackPathUrl() {
        return trackPathUrl;
    }

    public void setTrackPathUrl(String trackPathUrl) {
        this.trackPathUrl = trackPathUrl;
    }
}
