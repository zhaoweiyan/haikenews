package com.lcworld.haiwainet.ui.home.bean;

import java.util.ArrayList;

public class NoticeAppStatusBean {

    /**
     * eventType : attentionStatus
     * isAttention : 0
     */

    private String eventType;
    private String isAttention;
    private String url;
    /**
     * urls : ["http://news.youth.cn/sh/201912/W020191217205723974423.jpg","http://news.youth.cn/sh/201912/W020191217205724012072.jpg"]
     * current : 0
     */

    private int current;
    private ArrayList<String> urls;

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public String getIsAttention() {
        return isAttention;
    }

    public void setIsAttention(String isAttention) {
        this.isAttention = isAttention;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public int getCurrent() {
        return current;
    }

    public void setCurrent(int current) {
        this.current = current;
    }

    public ArrayList<String> getUrls() {
        return urls;
    }

    public void setUrls(ArrayList<String> urls) {
        this.urls = urls;
    }
}
