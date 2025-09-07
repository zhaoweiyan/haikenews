package com.lcworld.haiwainet.ui.mine.bean;

import java.io.Serializable;

/**
 * 作者 Wang
 * 日期 2017/11/15.
 * 描述 关注用户信息类
 */

public class IndexMapBean implements Serializable {

    public String imgUrl;
    public Double imgLon;
    public Double imgLat;
    public int number;

    public int getScale() {
        return scale;
    }

    public void setScale(int scale) {
        this.scale = scale;
    }

    public int scale;
    public Double topLeftLon, topLeftLat,
            bottomRightLon, bottomRightLat;

    public String getImgUrl() {
        return imgUrl;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public Double getImgLon() {
        return imgLon;
    }

    public void setImgLon(Double imgLon) {
        this.imgLon = imgLon;
    }

    public Double getImgLat() {
        return imgLat;
    }

    public void setImgLat(Double imgLat) {
        this.imgLat = imgLat;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    /*
    {
        "status": 200,
            "message": "success",
            "data": [
        {
            "imgUrl": "imgUrl0",
                "imgLon": 23,
                "imgLat": 49,
                "number": 4
        },
        {
            "imgUrl": "imgUrl1",
                "imgLon": 25,
                "imgLat": 50,
                "number": 2
        },
        {
            "imgUrl": "imgUrl2",
                "imgLon": 22,
                "imgLat": 52,
                "number": 4
        },
        {
            "imgUrl": "imgUrl3",
                "imgLon": 32,
                "imgLat": 45,
                "number": 8
        },
        {
            "imgUrl": "imgUrl4",
                "imgLon": 30,
                "imgLat": 50,
                "number": 7
        },
        {
            "imgUrl": "imgUrl5",
                "imgLon": 33,
                "imgLat": 52,
                "number": 1
        },
        {
            "imgUrl": "imgUrl6",
                "imgLon": 15,
                "imgLat": 49,
                "number": 8
        },
        {
            "imgUrl": "imgUrl7",
                "imgLon": 15,
                "imgLat": 50,
                "number": 8
        },
        {
            "imgUrl": "imgUrl8",
                "imgLon": 35,
                "imgLat": 54,
                "number": 1
        },
        {
            "imgUrl": "imgUrl9",
                "imgLon": 19,
                "imgLat": 52,
                "number": 6
        }
  ]
    }

*/
}