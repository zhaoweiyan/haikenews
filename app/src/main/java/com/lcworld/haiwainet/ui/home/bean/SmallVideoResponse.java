package com.lcworld.haiwainet.ui.home.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

import java.io.Serializable;

public class SmallVideoResponse extends BaseResponse implements Serializable {

    private SmallVideoListBean data;

    public SmallVideoListBean getData() {
        return data;
    }

    public void setData(SmallVideoListBean data) {
        this.data = data;
    }
}
