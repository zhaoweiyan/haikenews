package com.lcworld.haiwainet.ui.home.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

import java.util.List;

public class ChildChannelResponse extends BaseResponse {
    private List<ChildChannelBean> data;

    public List<ChildChannelBean> getData() {
        return data;
    }

    public void setData(List<ChildChannelBean> data) {
        this.data = data;
    }
}
