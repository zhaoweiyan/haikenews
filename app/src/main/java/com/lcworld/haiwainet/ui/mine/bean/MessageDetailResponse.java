package com.lcworld.haiwainet.ui.mine.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

import java.util.List;

/**
 * Created by 李振强 on 2018/11/25.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public class MessageDetailResponse extends BaseResponse {
    public List<MessageDetailBean> getData() {
        return data;
    }

    public void setData(List<MessageDetailBean> data) {
        this.data = data;
    }

    public List<MessageDetailBean>  data;

}
