package com.lcworld.haiwainet.ui.home.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

import java.io.Serializable;
import java.util.List;

public class OtherNewsResponse extends BaseResponse implements Serializable {
    private List<NewsInfoBean> data;

    public List<NewsInfoBean> getData() {
        return data;
    }

    public void setData(List<NewsInfoBean> data) {
        this.data = data;
    }
}
