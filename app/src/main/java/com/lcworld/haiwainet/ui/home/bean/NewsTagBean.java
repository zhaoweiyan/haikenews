package com.lcworld.haiwainet.ui.home.bean;

import java.io.Serializable;

/**
 * Created by Administrator on 2018/1/18.
 */

public class NewsTagBean implements Serializable{


    /**
     * hotStatus : null
     * id : 1
     * status : 1
     * tagCode : bq_01
     * tagIcon :
     * tagName : 热点视频
     * tagType : 6
     */

    private Object hotStatus;
    private int id;
    private int status;
    private String tagCode;
    private String tagIcon;
    private String tagName;
    private String tagType;

    public Object getHotStatus() {
        return hotStatus;
    }

    public void setHotStatus(Object hotStatus) {
        this.hotStatus = hotStatus;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getTagCode() {
        return tagCode;
    }

    public void setTagCode(String tagCode) {
        this.tagCode = tagCode;
    }

    public String getTagIcon() {
        return tagIcon;
    }

    public void setTagIcon(String tagIcon) {
        this.tagIcon = tagIcon;
    }

    public String getTagName() {
        return tagName;
    }

    public void setTagName(String tagName) {
        this.tagName = tagName;
    }

    public String getTagType() {
        return tagType;
    }

    public void setTagType(String tagType) {
        this.tagType = tagType;
    }
}
