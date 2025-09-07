package com.lcworld.haiwainet.ui.home.bean;

import java.io.Serializable;

public class SharePageBean implements Serializable {

    private String posterUrl;
    private String linkUrl;

    public String getPosterUrl() {
        return posterUrl;
    }

    public void setPosterUrl(String posterUrl) {
        this.posterUrl = posterUrl;
    }

    public String getLinkUrl() {
        return linkUrl;
    }

    public void setLinkUrl(String linkUrl) {
        this.linkUrl = linkUrl;
    }
}
