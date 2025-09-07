package com.lcworld.haiwainet.ui.main.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

public class AuthInfoResponse extends BaseResponse {
    private ImageAuthInfo data;

    public ImageAuthInfo getData() {
        return data;
    }

    public void setData(ImageAuthInfo data) {
        this.data = data;
    }
}
