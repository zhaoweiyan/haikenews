package com.lcworld.haiwainet.ui.main.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

import java.util.List;

/**
 * Created by zhao
 */
public class PutImagesResponse extends BaseResponse {
    public List<String> getData() {
        return data;
    }

    public void setData(List<String> data) {
        this.data = data;
    }

    public  List<String> data;
}
