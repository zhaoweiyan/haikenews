package com.lcworld.haiwainet.ui.home.bean;

import org.litepal.crud.DataSupport;

import java.io.Serializable;

/**
 * Created by Administrator on 2018/1/18.
 */

public class NewColumnBean extends DataSupport implements Serializable{


    /**
     * id : 0
     * userChannelId : 0
     * userCode : null
     * channelName : 美利坚
     * channelCode : 8
     * imeiCode : null
     * siteId : 0
     * createTime : null
     * lastModifyTime : null
     * sortNum : 1
     * status : 0
     */

    private int id;
    private int userChannelId;
    private Object userCode;
    private String channelName;
    private int channelCode;
    private Object imeiCode;
    private int siteId;
    private Object createTime;
    private Object lastModifyTime;
    private int sortNum;
    private int status;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserChannelId() {
        return userChannelId;
    }

    public void setUserChannelId(int userChannelId) {
        this.userChannelId = userChannelId;
    }

    public Object getUserCode() {
        return userCode;
    }

    public void setUserCode(Object userCode) {
        this.userCode = userCode;
    }

    public String getChannelName() {
        return channelName;
    }

    public void setChannelName(String channelName) {
        this.channelName = channelName;
    }

    public int getChannelCode() {
        return channelCode;
    }

    public void setChannelCode(int channelCode) {
        this.channelCode = channelCode;
    }

    public Object getImeiCode() {
        return imeiCode;
    }

    public void setImeiCode(Object imeiCode) {
        this.imeiCode = imeiCode;
    }

    public int getSiteId() {
        return siteId;
    }

    public void setSiteId(int siteId) {
        this.siteId = siteId;
    }

    public Object getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Object createTime) {
        this.createTime = createTime;
    }

    public Object getLastModifyTime() {
        return lastModifyTime;
    }

    public void setLastModifyTime(Object lastModifyTime) {
        this.lastModifyTime = lastModifyTime;
    }

    public int getSortNum() {
        return sortNum;
    }

    public void setSortNum(int sortNum) {
        this.sortNum = sortNum;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }
}
