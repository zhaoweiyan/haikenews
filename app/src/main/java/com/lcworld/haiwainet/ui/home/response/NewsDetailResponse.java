package com.lcworld.haiwainet.ui.home.response;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.home.bean.NewsDetailBean;

/**
 * Created by 李振强 on 2018/11/15.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public class NewsDetailResponse extends BaseResponse {
    public NewsDetailBean getData() {
        return data;
    }

    public void setData(NewsDetailBean data) {
        this.data = data;
    }

    private NewsDetailBean data;
}
