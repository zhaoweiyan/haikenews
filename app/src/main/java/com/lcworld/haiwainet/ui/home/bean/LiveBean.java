
package com.lcworld.haiwainet.ui.home.bean;

import java.io.Serializable;

/**
 * 视频的信息
 */
public class LiveBean implements Serializable {
    /**
     * width : null
     * url : http://ivi.bupt.edu.cn/hls/zjhd.m3u8
     * height : null
     */

    private String width;
    private String url;
    private String height;

    public String getWidth() {
        return width;
    }

    public void setWidth(String width) {
        this.width = width;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getHeight() {
        return height;
    }

    public void setHeight(String height) {
        this.height = height;
    }
}
