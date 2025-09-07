package com.lcworld.haiwainet.ui.home.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdContentBean;

public class AdResponse extends BaseResponse {
    private AdContentBean data;

    public AdContentBean getData() {
        return data;
    }

    public void setData(AdContentBean data) {
        this.data = data;
    }
}
