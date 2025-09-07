package com.lcworld.haiwainet.ui.home.bean;

import java.io.Serializable;

/**
 * 作者 Wang
 * 日期 2017/12/23.
 * 描述 新闻来源详情
 */

public class OriginBean implements Serializable {
    //返回的新数据结构 日期：18-01-31
    //        "origin": {
//                "siteId": null,
//                "status": 0,
//                "createTime": null,
//                "lastModifyTime": null,
//                "originId": 10579953091481600,
//                "originName": null,
//                "originUrl": "新浪网",
//                "icon": null,
//                "word": null,
//                "link": null,
//                "id": 10579953091481600
//    },
    private String siteId;
    private String status;
    private String createTime;
    private String lastModifyTime;
    private String originId;
    private String originName;
    private String originUrl;
    private String icon;
    private String word;
    private String link;
    private String id;
    private String sourceCode;
    private String sourceName;

    public String getSourceCode() {
        return sourceCode;
    }

    public void setSourceCode(String sourceCode) {
        this.sourceCode = sourceCode;
    }

    public String getSourceName() {
        return sourceName;
    }

    public void setSourceName(String sourceName) {
        this.sourceName = sourceName;
    }

    public String getSiteId() {
        return siteId;
    }

    public void setSiteId(String siteId) {
        this.siteId = siteId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getLastModifyTime() {
        return lastModifyTime;
    }

    public void setLastModifyTime(String lastModifyTime) {
        this.lastModifyTime = lastModifyTime;
    }

    public String getOriginId() {
        return originId;
    }

    public void setOriginId(String originId) {
        this.originId = originId;
    }

    public String getOriginName() {
        return originName;
    }

    public void setOriginName(String originName) {
        this.originName = originName;
    }

    public String getOriginUrl() {
        return originUrl;
    }

    public void setOriginUrl(String originUrl) {
        this.originUrl = originUrl;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getWord() {
        return word;
    }

    public void setWord(String word) {
        this.word = word;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
