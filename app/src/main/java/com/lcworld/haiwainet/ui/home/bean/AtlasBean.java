package com.lcworld.haiwainet.ui.home.bean;

import java.io.Serializable;

/**
 * 作者 Wang
 * 日期 2017/12/19.
 * 描述 图集的数据
 */

public class AtlasBean implements Serializable{

    private String imgUrl;
    private String fileDesc;


    public String getImgUrl() {
        return imgUrl;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public String getFileDesc() {
        return fileDesc;
    }

    public void setFileDesc(String fileDesc) {
        this.fileDesc = fileDesc;
    }


}
