package com.lcworld.haiwainet.ui.home.bean;

/**
 * Created by 李振强 on 2018/9/19.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public abstract class DetailsFunctionBean {
    private int imageId;
    private String imgUrl;
    private String title;

    public DetailsFunctionBean(int imageId, String title) {
        this.imageId = imageId;
        this.title = title;
    }

    public DetailsFunctionBean(String imgUrl, String title) {
        this.imgUrl = imgUrl;
        this.title = title;
    }

    public String getImgUrl() {
        return imgUrl;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public int getImageId() {
        return imageId;
    }

    public void setImageId(int imageId) {
        this.imageId = imageId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public abstract void onClick();
}
