package com.lcworld.haiwainet.ui.home.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

import java.io.Serializable;

public class AbordListResponse extends BaseResponse implements Serializable {
    private AbordListBean data;

    public AbordListBean getData() {
        return data;
    }

    public void setData(AbordListBean data) {
        this.data = data;
    }
}
