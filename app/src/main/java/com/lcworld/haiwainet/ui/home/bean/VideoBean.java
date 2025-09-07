
package com.lcworld.haiwainet.ui.home.bean;

import java.io.Serializable;

/**
 * 视频的信息
 */
public class VideoBean  implements Serializable {

    String length="0";//":null," +
    String width="0";//":null," +
    String url;//":"http://haikenews.static.haiwainet.cn/video/2019/11/22/a69e81e4-4cdf-49a1-9740-858bdde73caa.mp4",
    String height="0";//":null}
    String materialCode;//":null}

    String audioUrl;

    public String getAudioUrl() {
        return audioUrl;
    }

    public void setAudioUrl(String audioUrl) {
        this.audioUrl = audioUrl;
    }

    public String getLength() {
        return length;
    }

    public void setLength(String length) {
        this.length = length;
    }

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

    public String getMaterialCode() {
        return materialCode;
    }

    public void setMaterialCode(String materialCode) {
        this.materialCode = materialCode;
    }
}
