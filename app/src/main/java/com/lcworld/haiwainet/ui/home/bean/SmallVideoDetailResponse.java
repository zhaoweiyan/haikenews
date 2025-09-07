package com.lcworld.haiwainet.ui.home.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

public class SmallVideoDetailResponse extends BaseResponse {
    private SmallVideoDetailItemBean data;

    public SmallVideoDetailItemBean getData() {
        return data;
    }

    public void setData(SmallVideoDetailItemBean data) {
        this.data = data;
    }
}
