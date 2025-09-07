package com.lcworld.haiwainet.ui.home.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

public class BehaviorResponse extends BaseResponse {
    private BaseResponse data;

    public BaseResponse getData() {
        return data;
    }

    public void setData(BaseResponse data) {
        this.data = data;
    }
}
