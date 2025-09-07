package com.lcworld.haiwainet.ui.main.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

/**
 * Created by 李振强 on 2018/12/11.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public class HuatiDetailResonse extends BaseResponse{

    public HuatiDetailBean getData() {
        return data;
    }

    public void setData(HuatiDetailBean data) {
        this.data = data;
    }

    public HuatiDetailBean data;
}
