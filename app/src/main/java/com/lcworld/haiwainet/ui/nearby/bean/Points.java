/**
 * Copyright 2018 bejson.com
 */
package com.lcworld.haiwainet.ui.nearby.bean;

import java.io.Serializable;

/**
 * Auto-generated: 2018-06-05 15:12:21
 *
 * @author bejson.com (i@bejson.com)
 * @website http://www.bejson.com/java2pojo/
 */
public class Points implements Serializable{

    private String imgUrl;
    private double imgLon;
    private double imgLat;
    private long id;

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public String getImgUrl() {
        return imgUrl;
    }

    public void setImgLon(double imgLon) {
        this.imgLon = imgLon;
    }

    public double getImgLon() {
        return imgLon;
    }

    public void setImgLat(double imgLat) {
        this.imgLat = imgLat;
    }

    public double getImgLat() {
        return imgLat;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getId() {
        return id;
    }

}