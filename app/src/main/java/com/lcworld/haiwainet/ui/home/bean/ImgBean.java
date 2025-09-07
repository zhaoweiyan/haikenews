package com.lcworld.haiwainet.ui.home.bean;

import java.io.Serializable;

public class ImgBean implements Serializable {
    private String imgUrl;
    private int imgType=-1;//2 高清大图

    public String getImgUrl() {
        return imgUrl;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public int getImgType() {
        return imgType;
    }

    public void setImgType(int imgType) {
        this.imgType = imgType;
    }
}
