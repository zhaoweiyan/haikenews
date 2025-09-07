package com.lcworld.haiwainet.ui.mine.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

import java.util.List;

/**
 * Created by 李振强 on 2018/11/23.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public class MyMsgCountResponse extends BaseResponse {
    private List<MessageCountBean> data;

    public List<MessageCountBean> getData() {
        return data;
    }

    public void setData(List<MessageCountBean> data) {
        this.data = data;
    }
}
