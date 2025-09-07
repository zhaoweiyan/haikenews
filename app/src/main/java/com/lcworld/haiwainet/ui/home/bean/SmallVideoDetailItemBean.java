package com.lcworld.haiwainet.ui.home.bean;

public class SmallVideoDetailItemBean {
    private SmallVideoDetailBean item;
    private String host;
    private String osKey;
    private String shareUrl;

    public String getShareUrl() {
        return shareUrl;
    }

    public void setShareUrl(String shareUrl) {
        this.shareUrl = shareUrl;
    }

    public SmallVideoDetailBean getItem() {
        return item;
    }

    public void setItem(SmallVideoDetailBean item) {
        this.item = item;
    }

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public String getOsKey() {
        return osKey;
    }

    public void setOsKey(String osKey) {
        this.osKey = osKey;
    }
}
