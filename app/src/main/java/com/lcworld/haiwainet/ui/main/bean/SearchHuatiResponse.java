package com.lcworld.haiwainet.ui.main.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

import java.util.List;

/**
 * Created by zhao.
 * 作用：
 */
public class SearchHuatiResponse extends BaseResponse{
    public List<HuatiBean> getData() {
        return data;
    }

    public void setData(List<HuatiBean> data) {
        this.data = data;
    }

    public List<HuatiBean> data;
}
