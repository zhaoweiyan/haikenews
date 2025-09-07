package com.lcworld.haiwainet.ui.main.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

import java.util.List;

public class ShieldItemDataResponse extends BaseResponse {
    private List<ShieldItemDataBean> data;

    public List<ShieldItemDataBean> getData() {
        return data;
    }

    public void setData(List<ShieldItemDataBean> data) {
        this.data = data;
    }
}
