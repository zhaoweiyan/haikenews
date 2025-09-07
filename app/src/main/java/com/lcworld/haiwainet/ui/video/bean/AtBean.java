package com.lcworld.haiwainet.ui.video.bean;

import java.io.Serializable;

public class AtBean implements Serializable {
    /**
     * mediaType : pgc
     * mediaId : 1
     * mediaName : pgc媒体号1
     */

    private String mediaType;
    private String mediaId;
    private String mediaName;
    private String icon;

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getMediaType() {
        return mediaType;
    }

    public void setMediaType(String mediaType) {
        this.mediaType = mediaType;
    }

    public String getMediaId() {
        return mediaId;
    }

    public void setMediaId(String mediaId) {
        this.mediaId = mediaId;
    }

    public String getMediaName() {
        return mediaName;
    }

    public void setMediaName(String mediaName) {
        this.mediaName = mediaName;
    }
}

